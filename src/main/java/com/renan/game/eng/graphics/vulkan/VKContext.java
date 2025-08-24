package com.renan.game.eng.graphics.vulkan;

import com.renan.game.eng.core.Configuration;
import com.renan.game.eng.core.Window;

public class VKContext {

    private final VKDevice device;
    private final VKInstance instance;
    private final VKPhysicalDevice physDevice;
    private final VKSurface surface;

    public VKContext(Window window) {
        var cfg = Configuration.getInstance();
        instance = new VKInstance(cfg.getVkValidate());
        physDevice = VKPhysicalDevice.createPhysicalDevice(instance, cfg.getPhysicalDeviceName());
        device = new VKDevice(physDevice);
        surface = new VKSurface(instance, physDevice, window);
    }

    public void cleanup() {
        surface.cleanup(instance);
        device.cleanup();
        physDevice.cleanup();
        instance.cleanup();
    }

    public VKDevice getDevice() {
        return device;
    }

    public VKPhysicalDevice getPhysDevice() {
        return physDevice;
    }

    public VKSurface getSurface() {
        return surface;
    }
}
