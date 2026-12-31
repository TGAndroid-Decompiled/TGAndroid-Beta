package defpackage;

import android.opengl.GLES20;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
public final class y76 {
    public int a;
    public int b;
    public int c;
    public Serializable d;
    public Comparable e = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
    public Comparable f;

    public y76() {
        ?? r1 = new int[1];
        this.d = r1;
        int m = is9.m(is9.n(35633, "attribute vec4 aPosition;\nvarying vec2 vLocal;\nvoid main() {\n    gl_Position = aPosition;\n    vLocal = vec2(aPosition.x, -aPosition.y);\n}\n"), is9.n(35632, "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vLocal;\nuniform sampler2D uRadii;\nuniform float uEdge;\nfloat shapeSample(sampler2D t, float k) {\n    vec2 rg = texture2D(t, vec2((k + 0.5) / 512.0, 0.5)).rg;\n    return (rg.r * 65280.0 + rg.g * 255.0) / 65535.0;\n}\nfloat shapeRadius(sampler2D t, vec2 p) {\n    float u = fract(atan(p.y, p.x) / 6.28318531 + 1.0);\n    float x = u * 512.0 - 0.5;\n    float i = floor(x);\n    float f = x - i;\n    float r0 = shapeSample(t, i - 1.0), r1 = shapeSample(t, i), r2 = shapeSample(t, i + 1.0), r3 = shapeSample(t, i + 2.0);\n    return 0.5 * (2.0 * r1 + (r2 - r0) * f + (2.0 * r0 - 5.0 * r1 + 4.0 * r2 - r3) * f * f + (3.0 * r1 - r0 - 3.0 * r2 + r3) * f * f * f);\n}\nvoid main() {\n    float r = shapeRadius(uRadii, vLocal);\n    float outside = smoothstep(r - uEdge, r + uEdge, length(vLocal));\n    if (outside <= 0.0) discard;\n    gl_FragColor = vec4(0.0, 0.0, 0.0, outside);\n}\n"));
        this.a = m;
        this.b = GLES20.glGetUniformLocation(m, "uRadii");
        this.c = GLES20.glGetUniformLocation(m, "uEdge");
        FloatBuffer m2 = c50.m(ByteBuffer.allocateDirect(32));
        this.f = m2;
        m2.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 10497);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }

    public final void a(float[] fArr) {
        ByteBuffer byteBuffer = (ByteBuffer) this.e;
        byteBuffer.position(0);
        for (int i = 0; i < 512; i++) {
            int max = Math.max(0, Math.min(65535, Math.round(fArr[i] * 65535.0f)));
            byteBuffer.put((byte) (max >> 8)).put((byte) (max & 255)).put((byte) 0).put((byte) -1);
        }
        byteBuffer.position(0);
        GLES20.glBindTexture(3553, ((int[]) this.d)[0]);
        GLES20.glTexImage2D(3553, 0, 6408, 512, 1, 0, 6408, 5121, (ByteBuffer) this.e);
    }
}
