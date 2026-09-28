package com.wachi.sable_sa_compat;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue HIDE_FIRST_PERSON_ARMOR = BUILDER
            .comment("Whether to prevent Create SA armors to modify the first person player's hand")
            .define("hideFirstPersonArmor", true);

    public static final ModConfigSpec.BooleanValue NETHERITE_EXOSKELETON_FIRST_PERSON = BUILDER
            .comment("Whether to add netherite exoskeleton first person player hand model to have parity with the other exoskeletons")
            .comment("This is canceled by setting HIDE_FIRST_PERSON_ARMOR to true")
            .define("netherite_exoskeleton_first_person_hand", true);

    static final ModConfigSpec SPEC = BUILDER.build();
}

