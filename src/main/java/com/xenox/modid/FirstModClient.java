package com.xenox.modid;
import net.fabricmc.api.ClientModInitializer;

public class FirstModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.print("Client initialized");
    }
}
