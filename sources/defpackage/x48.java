package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class x48 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public ivb D;
    public boolean E;
    public final cn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public q79 a;
    public u88 b;
    public oka c;
    public oka d;
    public ji9 f;
    public final wua g;
    public RectF h;
    public e21 i;
    public ivb k;
    public ivb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public ny w;
    public final float[] x;
    public float[] y;
    public ivb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final bi9 e = new Object();

    public x48(wua wuaVar, Bitmap bitmap, int i, cn0 cn0Var) {
        this.F = cn0Var;
        this.g = wuaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) wuaVar.a) * ((int) wuaVar.b)) << 2);
        this.x = kwe.b(wuaVar.a, wuaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(wuaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(wuaVar.b);
        this.m.putFloat(wuaVar.a);
        this.m.putFloat(wuaVar.b);
        this.m.rewind();
        if (this.n == null) {
            ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
            this.n = allocateDirect2;
            allocateDirect2.order(ByteOrder.nativeOrder());
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.rewind();
        }
    }

    public final void a(boolean z) {
        int i = this.o;
        int[] iArr = this.t;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.o = 0;
        }
        ivb ivbVar = this.k;
        if (ivbVar != null) {
            ivbVar.a(z);
        }
        ivb ivbVar2 = this.D;
        if (ivbVar2 != null) {
            ivbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (ivb ivbVar3 : hashMap.values()) {
            if (ivbVar3 != null) {
                ivbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        ivb ivbVar4 = this.z;
        if (ivbVar4 != null) {
            ivbVar4.a(true);
        }
        ivb ivbVar5 = this.l;
        if (ivbVar5 != null) {
            ivbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (jka jkaVar : map.values()) {
                if (jkaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    jkaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        rbf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            wua wuaVar = this.g;
            GLES20.glViewport(0, 0, (int) wuaVar.a, (int) wuaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        q79 q79Var = this.a;
        if (q79Var != null) {
            q79Var.V();
        }
        bi9 bi9Var = this.e;
        bi9Var.h = 0;
        bi9Var.g = 0.0d;
        ByteBuffer byteBuffer = bi9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(u88 u88Var, int i, boolean z, kv5 kv5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new mm3(this, u88Var, i, z, kv5Var));
        }
    }

    public final defpackage.ny d(defpackage.u88 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x48.d(u88, int, android.graphics.RectF):ny");
    }

    public final ny e(oka okaVar, int i, RectF rectF) {
        boolean z;
        e21 e21Var = okaVar.a;
        if (e21Var == null) {
            e21Var = this.i;
        }
        if (this.F != null && (e21Var instanceof y11)) {
            z = true;
        } else {
            z = false;
        }
        ny m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        wua wuaVar = this.g;
        GLES20.glViewport(0, 0, (int) wuaVar.a, (int) wuaVar.b);
        jka jkaVar = (jka) this.r.get(e21Var.h(1));
        if (jkaVar == null) {
            return null;
        }
        GLES20.glUseProgram(jkaVar.a);
        GLES20.glUniformMatrix4fv(jkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(jkaVar.d("texture"), 0);
        GLES20.glUniform1i(jkaVar.d("mask"), 1);
        jka.a(jkaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((e21Var instanceof y11) && this.z != null) {
            GLES20.glUniform1i(jkaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (e21Var instanceof d21) {
            GLES20.glUniform1i(jkaVar.d("type"), okaVar.a.n());
            GLES20.glUniform2f(jkaVar.d("resolution"), wuaVar.a, wuaVar.b);
            GLES20.glUniform2f(jkaVar.d("center"), okaVar.b, okaVar.c);
            GLES20.glUniform2f(jkaVar.d("radius"), okaVar.d, okaVar.e);
            GLES20.glUniform1f(jkaVar.d("thickness"), okaVar.f);
            GLES20.glUniform1f(jkaVar.d("rounding"), okaVar.g);
            GLES20.glUniform2f(jkaVar.d("middle"), okaVar.i, okaVar.j);
            GLES20.glUniform1f(jkaVar.d("rotation"), okaVar.h);
            GLES20.glUniform1i(jkaVar.d("fill"), okaVar.l ? 1 : 0);
            GLES20.glUniform1f(jkaVar.d("arrowTriangleLength"), okaVar.k);
            GLES20.glUniform1i(jkaVar.d("composite"), 1);
            GLES20.glUniform1i(jkaVar.d("clear"), 0);
        }
        GLES20.glBlendFunc(1, 0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glBindFramebuffer(36160, 0);
        q79 q79Var = this.a;
        if (q79Var != null && this.s <= 0) {
            q79Var.V();
        }
        this.s--;
        bi9 bi9Var = this.e;
        bi9Var.h = 0;
        bi9Var.g = 0.0d;
        ByteBuffer byteBuffer = bi9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.J = 0.0f;
        this.H = false;
        this.I = 0.0f;
        this.d = null;
        this.b = null;
        this.c = null;
        return m;
    }

    public final RectF f() {
        wua wuaVar = this.g;
        return new RectF(0.0f, 0.0f, wuaVar.a, wuaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = ivb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final bq4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        ivb ivbVar;
        bq4 bq4Var;
        jka jkaVar;
        int i;
        int j2;
        ivb ivbVar2;
        int i2 = (int) rectF.left;
        int i3 = (int) rectF.top;
        int width = (int) rectF.width();
        int height = (int) rectF.height();
        GLES20.glGenFramebuffers(1, this.t, 0);
        int i4 = this.t[0];
        GLES20.glBindFramebuffer(36160, i4);
        GLES20.glGenTextures(1, this.t, 0);
        int i5 = this.t[0];
        GLES20.glBindTexture(3553, i5);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i5, 0);
        wua wuaVar = this.g;
        GLES20.glViewport(0, 0, (int) wuaVar.a, (int) wuaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            jka jkaVar2 = (jka) map.get(str);
            if (jkaVar2 != null) {
                GLES20.glUseProgram(jkaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = kwe.c(this.x, kwe.a(matrix));
                GLES20.glUniformMatrix4fv(jkaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(jkaVar2.d("texture"), 1);
                    GLES20.glUniform1i(jkaVar2.d("mask"), 0);
                    GLES20.glUniform1f(jkaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (ivbVar2 = this.D) != null) {
                        j2 = ivbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(jkaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (ivbVar = this.D) != null) {
                        j = ivbVar.c();
                    } else {
                        j = j();
                    }
                    GLES20.glBindTexture(3553, j);
                }
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
                GLES20.glBlendFunc(1, 0);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glDrawArrays(5, 0, 4);
                if (z3 && !z2 && (jkaVar = (jka) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(jkaVar.a);
                    GLES20.glUniformMatrix4fv(jkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(jkaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(jkaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(jkaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    hn0 hn0Var = this.F.m;
                    if (hn0Var != null) {
                        i = hn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(jkaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(jkaVar.d("mask"), 2);
                    GLES20.glActiveTexture(33986);
                    GLES20.glBindTexture(3553, j());
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (this.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
                this.u.limit((width * height) << 2);
                GLES20.glReadPixels(0, 0, width, height, 6408, 5121, this.u);
                if (z) {
                    bq4Var = new bq4(null, this.u, (byte) 13);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    bq4Var = new bq4(createBitmap, null, (byte) 13);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return bq4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            rbf.a();
        }
        return this.o;
    }

    public final int j() {
        ivb ivbVar = this.k;
        if (ivbVar != null) {
            return ivbVar.c();
        }
        return 0;
    }

    public final void k(oka okaVar) {
        if (okaVar == null) {
            return;
        }
        this.f.f(new s48(this, okaVar, (byte) 0));
    }

    public final void l(u88 u88Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        mo8[] mo8VarArr;
        double d2;
        double d3;
        float atan2;
        mo8 mo8Var;
        float f;
        double d4;
        boolean z3;
        mo8 mo8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = u88Var;
        if (u88Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            rbf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                wua wuaVar = this.g;
                GLES20.glViewport(0, 0, (int) wuaVar.a, (int) wuaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    e21 e21Var = u88Var.e;
                    int i3 = 2;
                    jka jkaVar = (jka) map.get(e21Var.h(2));
                    if (jkaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(jkaVar.a);
                    ivb ivbVar = (ivb) this.j.get(Integer.valueOf(e21Var.k()));
                    if (ivbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        ivbVar = new ivb(BitmapFactory.decodeResource(a.b.getResources(), e21Var.k(), options));
                        this.j.put(Integer.valueOf(e21Var.k()), ivbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, ivbVar.c());
                    GLES20.glUniformMatrix4fv(jkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(jkaVar.d("texture"), 0);
                    bi9 bi9Var = this.e;
                    if (!z2) {
                        bi9Var.f = this.f.getScaleX();
                    } else {
                        bi9Var.f = 1.0f;
                    }
                    bi9 bi9Var2 = this.e;
                    bi9Var2.a = u88Var.d;
                    bi9Var2.b = u88Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = u88Var.e.a();
                    }
                    bi9Var2.c = a;
                    u88Var.e.getClass();
                    bi9Var2.d = 0.0f;
                    bi9Var2.e = u88Var.e.g();
                    Vector vector = u88Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = u88Var.b;
                        if (size == 1) {
                            mo8[] mo8VarArr2 = new mo8[vector2.size()];
                            vector2.toArray(mo8VarArr2);
                            mo8 mo8Var3 = mo8VarArr2[0];
                            float f8 = ((bi9Var2.a * bi9Var2.e) * 1.0f) / bi9Var2.f;
                            mo8Var3.getClass();
                            PointF pointF = new PointF((float) mo8Var3.a, (float) mo8Var3.b);
                            if (Math.abs(bi9Var2.d) > 0.0f) {
                                f6 = bi9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = bi9Var2.c;
                            bi9Var2.c();
                            bi9Var2.b(1);
                            bi9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            mo8[] mo8VarArr3 = new mo8[size2];
                            vector2.toArray(mo8VarArr3);
                            bi9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                mo8 mo8Var4 = mo8VarArr3[i4];
                                int i5 = i4 + 1;
                                mo8 mo8Var5 = mo8VarArr3[i5];
                                double a2 = mo8Var4.a(mo8Var5);
                                int i6 = size2;
                                double d6 = mo8Var5.a - mo8Var4.a;
                                int i7 = i3;
                                double d7 = mo8Var5.b - mo8Var4.b;
                                double d8 = mo8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - mo8Var4.c;
                                mo8 mo8Var6 = new mo8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(bi9Var2.d) > f10) {
                                    mo8[] mo8VarArr4 = mo8VarArr3;
                                    atan2 = bi9Var2.d;
                                    mo8VarArr = mo8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    mo8VarArr = mo8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((bi9Var2.a * d3) * bi9Var2.e) * 1.0d) / bi9Var2.f);
                                double max = Math.max(1.0f, bi9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    mo8Var = new mo8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    mo8Var = mo8Var6;
                                }
                                float min = Math.min(1.0f, bi9Var2.c * 1.15f);
                                boolean z4 = mo8Var4.d;
                                boolean z5 = mo8Var5.d;
                                mo8[] mo8VarArr5 = mo8VarArr;
                                int i8 = bi9Var2.h;
                                bi9Var2.b((int) Math.ceil((a2 - bi9Var2.g) / max));
                                ByteBuffer byteBuffer = bi9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < bi9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = bi9Var2.g;
                                mo8 mo8Var7 = new mo8(mo8Var4.a + (mo8Var.a * d12), mo8Var4.b + (mo8Var.b * d12), mo8Var4.c + (mo8Var.c * d12));
                                double d13 = d12;
                                mo8 mo8Var8 = mo8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = bi9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        mo8Var2 = mo8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        mo8 mo8Var9 = mo8Var8;
                                        boolean a3 = bi9Var2.a(new PointF((float) mo8Var8.a, (float) mo8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        mo8 mo8Var10 = new mo8(mo8Var9.a + (mo8Var.a * max), mo8Var9.b + (mo8Var.b * max), mo8Var9.c + (mo8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        mo8Var8 = mo8Var10;
                                        mo8Var5 = mo8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        mo8Var2 = mo8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    bi9Var2.b(1);
                                    bi9Var2.a(new PointF((float) mo8Var2.a, (float) mo8Var2.b), f2, f3, min, -1);
                                }
                                bi9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                mo8VarArr3 = mo8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        u88Var.a = bi9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = bi9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = bi9Var2.j;
                            if (byteBuffer2 != null && bi9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = bi9Var2.j.getFloat();
                                float f15 = bi9Var2.j.getFloat();
                                float f16 = bi9Var2.j.getFloat();
                                float f17 = bi9Var2.j.getFloat();
                                float f18 = bi9Var2.j.getFloat();
                                RectF rectF2 = new RectF(f14 - f16, f15 - f16, f14 + f16, f15 + f16);
                                float f19 = rectF2.left;
                                float f20 = rectF2.top;
                                float f21 = rectF2.right;
                                float f22 = rectF2.bottom;
                                float[] fArr = new float[8];
                                fArr[0] = f19;
                                fArr[1] = f20;
                                fArr[i9] = f21;
                                fArr[3] = f20;
                                fArr[4] = f19;
                                fArr[5] = f22;
                                fArr[6] = f21;
                                fArr[7] = f22;
                                float centerX = rectF2.centerX();
                                float centerY = rectF2.centerY();
                                Matrix matrix = new Matrix();
                                matrix.setRotate((float) Math.toDegrees(f17), centerX, centerY);
                                matrix.mapPoints(fArr);
                                matrix.mapRect(rectF2);
                                rectF2.left = (int) Math.floor(rectF2.left);
                                rectF2.top = (int) Math.floor(rectF2.top);
                                rectF2.right = (int) Math.ceil(rectF2.right);
                                rectF2.bottom = (int) Math.ceil(rectF2.bottom);
                                rectF.union(rectF2);
                                if (i12 != 0) {
                                    c = 0;
                                    asFloatBuffer.put(fArr[0]);
                                    c2 = 1;
                                    asFloatBuffer.put(fArr[1]);
                                    f5 = 0.0f;
                                    asFloatBuffer.put(0.0f);
                                    asFloatBuffer.put(0.0f);
                                    asFloatBuffer.put(f18);
                                    i12++;
                                } else {
                                    f5 = 0.0f;
                                    c = 0;
                                    c2 = 1;
                                }
                                asFloatBuffer.put(fArr[c]);
                                asFloatBuffer.put(fArr[c2]);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(f18);
                                asFloatBuffer.put(fArr[i9]);
                                asFloatBuffer.put(fArr[3]);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(f18);
                                asFloatBuffer.put(fArr[4]);
                                asFloatBuffer.put(fArr[5]);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f18);
                                asFloatBuffer.put(fArr[6]);
                                asFloatBuffer.put(fArr[7]);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f18);
                                int i14 = i12 + 4;
                                if (i13 != i11) {
                                    asFloatBuffer.put(fArr[6]);
                                    asFloatBuffer.put(fArr[7]);
                                    asFloatBuffer.put(1.0f);
                                    asFloatBuffer.put(1.0f);
                                    asFloatBuffer.put(f18);
                                    i12 += 5;
                                } else {
                                    i12 = i14;
                                }
                            }
                            asFloatBuffer.position(0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 20, (Buffer) asFloatBuffer.slice());
                            GLES20.glEnableVertexAttribArray(0);
                            asFloatBuffer.position(i9);
                            GLES20.glVertexAttribPointer(1, 2, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                            GLES20.glEnableVertexAttribArray(1);
                            asFloatBuffer.position(4);
                            GLES20.glVertexAttribPointer(2, 1, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                            GLES20.glEnableVertexAttribArray(2);
                            i = 0;
                            GLES20.glDrawArrays(5, 0, i12);
                        }
                    }
                    i2 = 36160;
                } else {
                    return;
                }
            } else {
                i = 0;
                i2 = 36160;
            }
            GLES20.glBindFramebuffer(i2, i);
            q79 q79Var = this.a;
            if (q79Var != null) {
                q79Var.V();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final ny m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        ny nyVar = new ny((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((ji9) this.a.b).b.b(UUID.randomUUID(), new u48(this, nyVar, (byte) 1));
        return nyVar;
    }

    public final void n(int r19, defpackage.u88 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x48.n(int, u88, float):void");
    }

    public final void o(int i, int i2, oka okaVar, float f) {
        jka jkaVar;
        int currentColor;
        int i3;
        if (okaVar != null) {
            e21 e21Var = this.i;
            d21 d21Var = okaVar.a;
            if (d21Var != null && i == this.q) {
                e21Var = d21Var;
            }
            if (e21Var != null && this.f != null && (jkaVar = (jka) this.r.get(e21Var.h(0))) != null) {
                GLES20.glUseProgram(jkaVar.a);
                GLES20.glUniformMatrix4fv(jkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(jkaVar.d("texture"), 0);
                GLES20.glUniform1i(jkaVar.d("mask"), 1);
                jka.a(jkaVar.d("color"), vo2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (e21Var instanceof d21) {
                    GLES20.glUniform1i(jkaVar.d("type"), ((d21) e21Var).n());
                    int d = jkaVar.d("resolution");
                    wua wuaVar = this.g;
                    GLES20.glUniform2f(d, wuaVar.a, wuaVar.b);
                    GLES20.glUniform2f(jkaVar.d("center"), okaVar.b, okaVar.c);
                    GLES20.glUniform2f(jkaVar.d("radius"), okaVar.d, okaVar.e);
                    GLES20.glUniform1f(jkaVar.d("thickness"), okaVar.f);
                    GLES20.glUniform1f(jkaVar.d("rounding"), okaVar.g);
                    GLES20.glUniform2f(jkaVar.d("middle"), okaVar.i, okaVar.j);
                    GLES20.glUniform1f(jkaVar.d("rotation"), okaVar.h);
                    GLES20.glUniform1i(jkaVar.d("fill"), okaVar.l ? 1 : 0);
                    GLES20.glUniform1f(jkaVar.d("arrowTriangleLength"), okaVar.k);
                    GLES20.glUniform1i(jkaVar.d("composite"), 0);
                    int d2 = jkaVar.d("clear");
                    if (okaVar == this.d) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    GLES20.glUniform1i(d2, i3);
                }
                GLES20.glBlendFunc(1, 771);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glDrawArrays(5, 0, 4);
                rbf.a();
            }
        }
    }

    public final void p(ny nyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        q79 q79Var;
        ivb ivbVar;
        if (nyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) nyVar.d);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Inflater inflater = new Inflater(true);
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        inflater.setInput(bArr, 0, read);
                    }
                    while (true) {
                        int inflate = inflater.inflate(bArr2, 0, 1024);
                        if (inflate == 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, inflate);
                    }
                    if (inflater.finished()) {
                        break;
                    }
                    inflater.needsInput();
                }
                inflater.end();
                ByteBuffer wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                byteArrayOutputStream.close();
                fileInputStream.close();
                byteBuffer = wrap;
            } catch (Exception e) {
                lf4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (nyVar.b && (ivbVar = this.D) != null) {
                j = ivbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) nyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) nyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (q79Var = this.a) != null) {
                q79Var.V();
            }
            if (z && (file = (File) nyVar.d) != null) {
                file.delete();
                nyVar.d = null;
            }
        }
    }

    public final void q(e21 e21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = e21Var;
        if ((e21Var instanceof y11) && (bitmap = this.A) != null && this.F == null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = this.B;
            if (i == 90 || i == 270 || i == -90) {
                height = width;
                width = height;
            }
            if (this.C == null) {
                this.C = Bitmap.createBitmap((int) (width / 8.0f), (int) (height / 8.0f), Bitmap.Config.ARGB_8888);
            }
            Canvas canvas = new Canvas(this.C);
            canvas.save();
            canvas.scale(0.125f, 0.125f);
            if (this.M != null) {
                this.M = new Paint(1);
            }
            canvas.save();
            canvas.rotate(i);
            if (i == 90) {
                canvas.translate(0.0f, -width);
            } else if (i == 180) {
                canvas.translate(-width, -height);
            } else if (i == 270) {
                canvas.translate(-height, 0.0f);
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.M);
            canvas.restore();
            ji9 ji9Var = this.f;
            if (ji9Var != null && (c = ji9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            ivb ivbVar = this.z;
            if (ivbVar != null) {
                ivbVar.a(false);
            }
            this.z = new ivb(this.C);
        }
    }
}
