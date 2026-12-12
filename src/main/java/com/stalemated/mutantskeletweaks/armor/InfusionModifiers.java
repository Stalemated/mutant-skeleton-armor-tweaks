package com.stalemated.mutantskeletweaks.armor;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

public final class InfusionModifiers {
    private InfusionModifiers() {
    }

    public record Bonus<A>(A attribute, AttributeModifier modifier) {
    }

    public static <A> Multimap<A, AttributeModifier> merge(Multimap<A, AttributeModifier> current, List<Bonus<A>> bonuses, Predicate<A> sumsWithSameId) {
        Multimap<A, AttributeModifier> merged = HashMultimap.create(current);
        for (Bonus<A> bonus : bonuses) {
            Optional<AttributeModifier> sameId = sumsWithSameId.test(bonus.attribute())
                    ? withId(merged.get(bonus.attribute()), bonus.modifier().getId())
                    : Optional.empty();

            if (sameId.isEmpty()) {
                merged.put(bonus.attribute(), bonus.modifier());
                continue;
            }

            merged.remove(bonus.attribute(), sameId.get());
            merged.put(bonus.attribute(), summed(sameId.get(), bonus.modifier()));
        }
        return merged;
    }

    private static Optional<AttributeModifier> withId(Iterable<AttributeModifier> modifiers, UUID id) {
        for (AttributeModifier modifier : modifiers) {
            if (modifier.getId().equals(id)) return Optional.of(modifier);
        }
        return Optional.empty();
    }

    private static AttributeModifier summed(AttributeModifier existing, AttributeModifier bonus) {
        return new AttributeModifier(existing.getId(), existing.getName(), existing.getAmount() + bonus.getAmount(), existing.getOperation());
    }
}
