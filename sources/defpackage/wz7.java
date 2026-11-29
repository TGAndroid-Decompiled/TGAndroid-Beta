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
public final class wz7 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public zpb D;
    public boolean E;
    public final tm0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public dr8 a;
    public r38 b;
    public mfa c;
    public mfa d;
    public hd9 f;
    public final kpa g;
    public RectF h;
    public v11 i;
    public zpb k;
    public zpb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public ry w;
    public final float[] x;
    public float[] y;
    public zpb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final zc9 e = new Object();

    public wz7(kpa kpaVar, Bitmap bitmap, int i, tm0 tm0Var) {
        this.F = tm0Var;
        this.g = kpaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) kpaVar.a) * ((int) kpaVar.b)) << 2);
        this.x = tqe.b(kpaVar.a, kpaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(kpaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(kpaVar.b);
        this.m.putFloat(kpaVar.a);
        this.m.putFloat(kpaVar.b);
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
        zpb zpbVar = this.k;
        if (zpbVar != null) {
            zpbVar.a(z);
        }
        zpb zpbVar2 = this.D;
        if (zpbVar2 != null) {
            zpbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (zpb zpbVar3 : hashMap.values()) {
            if (zpbVar3 != null) {
                zpbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        zpb zpbVar4 = this.z;
        if (zpbVar4 != null) {
            zpbVar4.a(true);
        }
        zpb zpbVar5 = this.l;
        if (zpbVar5 != null) {
            zpbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (ifa ifaVar : map.values()) {
                if (ifaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    ifaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        u5f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            kpa kpaVar = this.g;
            GLES20.glViewport(0, 0, (int) kpaVar.a, (int) kpaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        dr8 dr8Var = this.a;
        if (dr8Var != null) {
            dr8Var.a0();
        }
        zc9 zc9Var = this.e;
        zc9Var.h = 0;
        zc9Var.g = 0.0d;
        ByteBuffer byteBuffer = zc9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(r38 r38Var, int i, boolean z, tr5 tr5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new nl3(this, r38Var, i, z, tr5Var));
        }
    }

    public final defpackage.ry d(defpackage.r38 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz7.d(r38, int, android.graphics.RectF):ry");
    }

    public final ry e(mfa mfaVar, int i, RectF rectF) {
        boolean z;
        v11 v11Var = mfaVar.a;
        if (v11Var == null) {
            v11Var = this.i;
        }
        if (this.F != null && (v11Var instanceof p11)) {
            z = true;
        } else {
            z = false;
        }
        ry m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        kpa kpaVar = this.g;
        GLES20.glViewport(0, 0, (int) kpaVar.a, (int) kpaVar.b);
        ifa ifaVar = (ifa) this.r.get(v11Var.h(1));
        if (ifaVar == null) {
            return null;
        }
        GLES20.glUseProgram(ifaVar.a);
        GLES20.glUniformMatrix4fv(ifaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(ifaVar.d("texture"), 0);
        GLES20.glUniform1i(ifaVar.d("mask"), 1);
        ifa.a(ifaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((v11Var instanceof p11) && this.z != null) {
            GLES20.glUniform1i(ifaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (v11Var instanceof u11) {
            GLES20.glUniform1i(ifaVar.d("type"), mfaVar.a.n());
            GLES20.glUniform2f(ifaVar.d("resolution"), kpaVar.a, kpaVar.b);
            GLES20.glUniform2f(ifaVar.d("center"), mfaVar.b, mfaVar.c);
            GLES20.glUniform2f(ifaVar.d("radius"), mfaVar.d, mfaVar.e);
            GLES20.glUniform1f(ifaVar.d("thickness"), mfaVar.f);
            GLES20.glUniform1f(ifaVar.d("rounding"), mfaVar.g);
            GLES20.glUniform2f(ifaVar.d("middle"), mfaVar.i, mfaVar.j);
            GLES20.glUniform1f(ifaVar.d("rotation"), mfaVar.h);
            GLES20.glUniform1i(ifaVar.d("fill"), mfaVar.l ? 1 : 0);
            GLES20.glUniform1f(ifaVar.d("arrowTriangleLength"), mfaVar.k);
            GLES20.glUniform1i(ifaVar.d("composite"), 1);
            GLES20.glUniform1i(ifaVar.d("clear"), 0);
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
        dr8 dr8Var = this.a;
        if (dr8Var != null && this.s <= 0) {
            dr8Var.a0();
        }
        this.s--;
        zc9 zc9Var = this.e;
        zc9Var.h = 0;
        zc9Var.g = 0.0d;
        ByteBuffer byteBuffer = zc9Var.j;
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
        kpa kpaVar = this.g;
        return new RectF(0.0f, 0.0f, kpaVar.a, kpaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = zpb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final pk4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        zpb zpbVar;
        pk4 pk4Var;
        ifa ifaVar;
        int i;
        int j2;
        zpb zpbVar2;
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
        kpa kpaVar = this.g;
        GLES20.glViewport(0, 0, (int) kpaVar.a, (int) kpaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            ifa ifaVar2 = (ifa) map.get(str);
            if (ifaVar2 != null) {
                GLES20.glUseProgram(ifaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = tqe.c(this.x, tqe.a(matrix));
                GLES20.glUniformMatrix4fv(ifaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(ifaVar2.d("texture"), 1);
                    GLES20.glUniform1i(ifaVar2.d("mask"), 0);
                    GLES20.glUniform1f(ifaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (zpbVar2 = this.D) != null) {
                        j2 = zpbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(ifaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (zpbVar = this.D) != null) {
                        j = zpbVar.c();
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
                if (z3 && !z2 && (ifaVar = (ifa) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(ifaVar.a);
                    GLES20.glUniformMatrix4fv(ifaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(ifaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(ifaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(ifaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    ym0 ym0Var = this.F.m;
                    if (ym0Var != null) {
                        i = ym0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(ifaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(ifaVar.d("mask"), 2);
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
                    pk4Var = new pk4(null, this.u, (byte) 14);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    pk4Var = new pk4(createBitmap, null, (byte) 14);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return pk4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            u5f.a();
        }
        return this.o;
    }

    public final int j() {
        zpb zpbVar = this.k;
        if (zpbVar != null) {
            return zpbVar.c();
        }
        return 0;
    }

    public final void k(mfa mfaVar) {
        if (mfaVar == null) {
            return;
        }
        this.f.f(new sz7(this, mfaVar, (byte) 0));
    }

    public final void l(r38 r38Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        hj8[] hj8VarArr;
        double d2;
        double d3;
        float atan2;
        hj8 hj8Var;
        float f;
        double d4;
        boolean z3;
        hj8 hj8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = r38Var;
        if (r38Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            u5f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                kpa kpaVar = this.g;
                GLES20.glViewport(0, 0, (int) kpaVar.a, (int) kpaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    v11 v11Var = r38Var.e;
                    int i3 = 2;
                    ifa ifaVar = (ifa) map.get(v11Var.h(2));
                    if (ifaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(ifaVar.a);
                    zpb zpbVar = (zpb) this.j.get(Integer.valueOf(v11Var.k()));
                    if (zpbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        zpbVar = new zpb(BitmapFactory.decodeResource(a.b.getResources(), v11Var.k(), options));
                        this.j.put(Integer.valueOf(v11Var.k()), zpbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, zpbVar.c());
                    GLES20.glUniformMatrix4fv(ifaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(ifaVar.d("texture"), 0);
                    zc9 zc9Var = this.e;
                    if (!z2) {
                        zc9Var.f = this.f.getScaleX();
                    } else {
                        zc9Var.f = 1.0f;
                    }
                    zc9 zc9Var2 = this.e;
                    zc9Var2.a = r38Var.d;
                    zc9Var2.b = r38Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = r38Var.e.a();
                    }
                    zc9Var2.c = a;
                    r38Var.e.getClass();
                    zc9Var2.d = 0.0f;
                    zc9Var2.e = r38Var.e.g();
                    Vector vector = r38Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = r38Var.b;
                        if (size == 1) {
                            hj8[] hj8VarArr2 = new hj8[vector2.size()];
                            vector2.toArray(hj8VarArr2);
                            hj8 hj8Var3 = hj8VarArr2[0];
                            float f8 = ((zc9Var2.a * zc9Var2.e) * 1.0f) / zc9Var2.f;
                            hj8Var3.getClass();
                            PointF pointF = new PointF((float) hj8Var3.a, (float) hj8Var3.b);
                            if (Math.abs(zc9Var2.d) > 0.0f) {
                                f6 = zc9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = zc9Var2.c;
                            zc9Var2.c();
                            zc9Var2.b(1);
                            zc9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            hj8[] hj8VarArr3 = new hj8[size2];
                            vector2.toArray(hj8VarArr3);
                            zc9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                hj8 hj8Var4 = hj8VarArr3[i4];
                                int i5 = i4 + 1;
                                hj8 hj8Var5 = hj8VarArr3[i5];
                                double a2 = hj8Var4.a(hj8Var5);
                                int i6 = size2;
                                double d6 = hj8Var5.a - hj8Var4.a;
                                int i7 = i3;
                                double d7 = hj8Var5.b - hj8Var4.b;
                                double d8 = hj8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - hj8Var4.c;
                                hj8 hj8Var6 = new hj8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(zc9Var2.d) > f10) {
                                    hj8[] hj8VarArr4 = hj8VarArr3;
                                    atan2 = zc9Var2.d;
                                    hj8VarArr = hj8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    hj8VarArr = hj8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((zc9Var2.a * d3) * zc9Var2.e) * 1.0d) / zc9Var2.f);
                                double max = Math.max(1.0f, zc9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    hj8Var = new hj8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    hj8Var = hj8Var6;
                                }
                                float min = Math.min(1.0f, zc9Var2.c * 1.15f);
                                boolean z4 = hj8Var4.d;
                                boolean z5 = hj8Var5.d;
                                hj8[] hj8VarArr5 = hj8VarArr;
                                int i8 = zc9Var2.h;
                                zc9Var2.b((int) Math.ceil((a2 - zc9Var2.g) / max));
                                ByteBuffer byteBuffer = zc9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < zc9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = zc9Var2.g;
                                hj8 hj8Var7 = new hj8(hj8Var4.a + (hj8Var.a * d12), hj8Var4.b + (hj8Var.b * d12), hj8Var4.c + (hj8Var.c * d12));
                                double d13 = d12;
                                hj8 hj8Var8 = hj8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = zc9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        hj8Var2 = hj8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        hj8 hj8Var9 = hj8Var8;
                                        boolean a3 = zc9Var2.a(new PointF((float) hj8Var8.a, (float) hj8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        hj8 hj8Var10 = new hj8(hj8Var9.a + (hj8Var.a * max), hj8Var9.b + (hj8Var.b * max), hj8Var9.c + (hj8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        hj8Var8 = hj8Var10;
                                        hj8Var5 = hj8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        hj8Var2 = hj8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    zc9Var2.b(1);
                                    zc9Var2.a(new PointF((float) hj8Var2.a, (float) hj8Var2.b), f2, f3, min, -1);
                                }
                                zc9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                hj8VarArr3 = hj8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        r38Var.a = zc9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = zc9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = zc9Var2.j;
                            if (byteBuffer2 != null && zc9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = zc9Var2.j.getFloat();
                                float f15 = zc9Var2.j.getFloat();
                                float f16 = zc9Var2.j.getFloat();
                                float f17 = zc9Var2.j.getFloat();
                                float f18 = zc9Var2.j.getFloat();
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
            dr8 dr8Var = this.a;
            if (dr8Var != null) {
                dr8Var.a0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final ry m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        ry ryVar = new ry((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((hd9) this.a.b).b.b(UUID.randomUUID(), new uz7(this, ryVar, (byte) 1));
        return ryVar;
    }

    public final void n(int r19, defpackage.r38 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz7.n(int, r38, float):void");
    }

    public final void o(int i, int i2, mfa mfaVar, float f) {
        ifa ifaVar;
        int currentColor;
        int i3;
        if (mfaVar != null) {
            v11 v11Var = this.i;
            u11 u11Var = mfaVar.a;
            if (u11Var != null && i == this.q) {
                v11Var = u11Var;
            }
            if (v11Var != null && this.f != null && (ifaVar = (ifa) this.r.get(v11Var.h(0))) != null) {
                GLES20.glUseProgram(ifaVar.a);
                GLES20.glUniformMatrix4fv(ifaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(ifaVar.d("texture"), 0);
                GLES20.glUniform1i(ifaVar.d("mask"), 1);
                ifa.a(ifaVar.d("color"), co2.p(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (v11Var instanceof u11) {
                    GLES20.glUniform1i(ifaVar.d("type"), ((u11) v11Var).n());
                    int d = ifaVar.d("resolution");
                    kpa kpaVar = this.g;
                    GLES20.glUniform2f(d, kpaVar.a, kpaVar.b);
                    GLES20.glUniform2f(ifaVar.d("center"), mfaVar.b, mfaVar.c);
                    GLES20.glUniform2f(ifaVar.d("radius"), mfaVar.d, mfaVar.e);
                    GLES20.glUniform1f(ifaVar.d("thickness"), mfaVar.f);
                    GLES20.glUniform1f(ifaVar.d("rounding"), mfaVar.g);
                    GLES20.glUniform2f(ifaVar.d("middle"), mfaVar.i, mfaVar.j);
                    GLES20.glUniform1f(ifaVar.d("rotation"), mfaVar.h);
                    GLES20.glUniform1i(ifaVar.d("fill"), mfaVar.l ? 1 : 0);
                    GLES20.glUniform1f(ifaVar.d("arrowTriangleLength"), mfaVar.k);
                    GLES20.glUniform1i(ifaVar.d("composite"), 0);
                    int d2 = ifaVar.d("clear");
                    if (mfaVar == this.d) {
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
                u5f.a();
            }
        }
    }

    public final void p(ry ryVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        dr8 dr8Var;
        zpb zpbVar;
        if (ryVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) ryVar.d);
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
                fd4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (ryVar.b && (zpbVar = this.D) != null) {
                j = zpbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) ryVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) ryVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (dr8Var = this.a) != null) {
                dr8Var.a0();
            }
            if (z && (file = (File) ryVar.d) != null) {
                file.delete();
                ryVar.d = null;
            }
        }
    }

    public final void q(v11 v11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = v11Var;
        if ((v11Var instanceof p11) && (bitmap = this.A) != null && this.F == null) {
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
            hd9 hd9Var = this.f;
            if (hd9Var != null && (c = hd9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            zpb zpbVar = this.z;
            if (zpbVar != null) {
                zpbVar.a(false);
            }
            this.z = new zpb(this.C);
        }
    }
}
