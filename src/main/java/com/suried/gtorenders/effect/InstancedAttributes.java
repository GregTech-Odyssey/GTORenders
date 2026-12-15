package com.suried.gtorenders.effect;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.lwjgl.opengl.ARBInstancedArrays;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33;

@OnlyIn(Dist.CLIENT)
final class InstancedAttributes {

    private static final boolean CORE;
    private static final boolean AVAILABLE;

    static {
        var caps = GL.getCapabilities();
        CORE = caps.glVertexAttribDivisor != 0L;
        AVAILABLE = caps.OpenGL32 && caps.glDrawArraysInstanced != 0L && (CORE || caps.glVertexAttribDivisorARB != 0L);
    }

    private InstancedAttributes() {}

    static boolean available() {
        return AVAILABLE;
    }

    static void divisor(int location, int divisor) {
        if (CORE) GL33.glVertexAttribDivisor(location, divisor);
        else ARBInstancedArrays.glVertexAttribDivisorARB(location, divisor);
    }
}
