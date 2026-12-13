package tronka.justsync;

import com.mojang.authlib.GameProfile;

import net.minecraft.commands.CommandSourceStack;

import java.util.UUID;
import java.util.function.Predicate;

public class CompatUtil {

    private CompatUtil() {}

    public enum PermissionLevel {
       ALL(0),
       MODERATORS(1),
       GAMEMASTERS(2),
       ADMINS(3),
       OWNERS(4);

        private int level;
        private PermissionLevel(int level) {
            this.level = level;
        }
    }

    //? if >= 1.21.11 {
    public static net.minecraft.server.permissions.PermissionLevel getPermissionLevel(
            PermissionLevel level) {
        return net.minecraft.server.permissions.PermissionLevel.byId(level.level);
    }
    //?} else {
    /*public static int getPermissionLevel(PermissionLevel level) {
        return level.level;
    }
    *///?}

    public record Profile(String name, UUID id) {
        //? if >= 1.21.9 {
        public static Profile wrap(net.minecraft.server.players.NameAndId profile) {
            return new Profile(profile.name(), profile.id());
        }
        //?}
        public static Profile wrap(GameProfile profile) {
            //? if >= 1.21.9 {
            return new Profile(profile.name(), profile.id());
            //?} else {
            /*return new Profile(profile.getName(), profile.getId());
            *///?}
        }

        public /*$ profile_class {*/ net.minecraft.server.players.NameAndId/*$}*/ unwrap() {
            return new /*$ profile_class {*/ net.minecraft.server.players.NameAndId/*$}*/(this.id, this.name);
        }
    }

    public static Predicate<CommandSourceStack> requirePermission(
            String node, PermissionLevel level) {
        //? if >= 26.1 {
        String[] parts = node.split("\\.", 2);
        return net.fabricmc.fabric.api.permission.v1.PermissionPredicates.require(
                net.minecraft.resources.Identifier.fromNamespaceAndPath(parts[0], parts[1]),
                getPermissionLevel(level));
        //?} else {
        /*return me.lucko.fabric.api.permissions.v0.Permissions.require(
                node, getPermissionLevel(level));
        *///?}
    }

    public static Predicate<CommandSourceStack> requirePermission(
            String node, boolean defaultValue) {
        //? if >= 26.1 {
        String[] parts = node.split("\\.", 2);
        return net.fabricmc.fabric.api.permission.v1.PermissionPredicates.require(
                net.minecraft.resources.Identifier.fromNamespaceAndPath(parts[0], parts[1]),
                defaultValue);
        //?} else {
        /*return me.lucko.fabric.api.permissions.v0.Permissions.require(
                node, defaultValue);
        *///?}
    }
}
