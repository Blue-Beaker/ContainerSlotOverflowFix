package io.bluebeaker.containeroverflowfix;

import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.Config.Comment;
import net.minecraftforge.common.config.Config.LangKey;
import net.minecraftforge.common.config.Config.Type;

@Config(modid = ContainerOverflowFix.MODID,type = Type.INSTANCE,category = "general")
public class ContainerOverflowFixConfig {
    @Comment("Example")
    @LangKey("config.containeroverflowfix.example.name")
    public static boolean example = true;
}