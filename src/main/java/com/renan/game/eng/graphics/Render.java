package com.renan.game.eng.graphics;

import com.renan.game.eng.core.Context;
import com.renan.game.eng.graphics.vulkan.VKContext;

public class Render {
    public final VKContext vkContext;

    public Render(Context ctx) {
        vkContext = new VKContext(ctx.window());
    }

    public void cleanup() {
        vkContext.cleanup();
    }

    public void render(Context ctx) {

    }
}
