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
public final class w18 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public dsb D;
    public boolean E;
    public final em0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public jc9 a;
    public t58 b;
    public rha c;
    public rha d;
    public jf9 f;
    public final qra g;
    public RectF h;
    public h11 i;
    public dsb k;
    public dsb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public px w;
    public final float[] x;
    public float[] y;
    public dsb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final bf9 e = new Object();

    public w18(qra qraVar, Bitmap bitmap, int i, em0 em0Var) {
        this.F = em0Var;
        this.g = qraVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) qraVar.a) * ((int) qraVar.b)) << 2);
        this.x = gte.b(qraVar.a, qraVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(qraVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(qraVar.b);
        this.m.putFloat(qraVar.a);
        this.m.putFloat(qraVar.b);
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
        dsb dsbVar = this.k;
        if (dsbVar != null) {
            dsbVar.a(z);
        }
        dsb dsbVar2 = this.D;
        if (dsbVar2 != null) {
            dsbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (dsb dsbVar3 : hashMap.values()) {
            if (dsbVar3 != null) {
                dsbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        dsb dsbVar4 = this.z;
        if (dsbVar4 != null) {
            dsbVar4.a(true);
        }
        dsb dsbVar5 = this.l;
        if (dsbVar5 != null) {
            dsbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (nha nhaVar : map.values()) {
                if (nhaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    nhaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        g8f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            qra qraVar = this.g;
            GLES20.glViewport(0, 0, (int) qraVar.a, (int) qraVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        jc9 jc9Var = this.a;
        if (jc9Var != null) {
            jc9Var.f0();
        }
        bf9 bf9Var = this.e;
        bf9Var.h = 0;
        bf9Var.g = 0.0d;
        ByteBuffer byteBuffer = bf9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(t58 t58Var, int i, boolean z, xs5 xs5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new kl3(this, t58Var, i, z, xs5Var));
        }
    }

    public final defpackage.px d(defpackage.t58 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w18.d(t58, int, android.graphics.RectF):px");
    }

    public final px e(rha rhaVar, int i, RectF rectF) {
        boolean z;
        h11 h11Var = rhaVar.a;
        if (h11Var == null) {
            h11Var = this.i;
        }
        if (this.F != null && (h11Var instanceof b11)) {
            z = true;
        } else {
            z = false;
        }
        px m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        qra qraVar = this.g;
        GLES20.glViewport(0, 0, (int) qraVar.a, (int) qraVar.b);
        nha nhaVar = (nha) this.r.get(h11Var.h(1));
        if (nhaVar == null) {
            return null;
        }
        GLES20.glUseProgram(nhaVar.a);
        GLES20.glUniformMatrix4fv(nhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(nhaVar.d("texture"), 0);
        GLES20.glUniform1i(nhaVar.d("mask"), 1);
        nha.a(nhaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((h11Var instanceof b11) && this.z != null) {
            GLES20.glUniform1i(nhaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (h11Var instanceof g11) {
            GLES20.glUniform1i(nhaVar.d("type"), rhaVar.a.n());
            GLES20.glUniform2f(nhaVar.d("resolution"), qraVar.a, qraVar.b);
            GLES20.glUniform2f(nhaVar.d("center"), rhaVar.b, rhaVar.c);
            GLES20.glUniform2f(nhaVar.d("radius"), rhaVar.d, rhaVar.e);
            GLES20.glUniform1f(nhaVar.d("thickness"), rhaVar.f);
            GLES20.glUniform1f(nhaVar.d("rounding"), rhaVar.g);
            GLES20.glUniform2f(nhaVar.d("middle"), rhaVar.i, rhaVar.j);
            GLES20.glUniform1f(nhaVar.d("rotation"), rhaVar.h);
            GLES20.glUniform1i(nhaVar.d("fill"), rhaVar.l ? 1 : 0);
            GLES20.glUniform1f(nhaVar.d("arrowTriangleLength"), rhaVar.k);
            GLES20.glUniform1i(nhaVar.d("composite"), 1);
            GLES20.glUniform1i(nhaVar.d("clear"), 0);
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
        jc9 jc9Var = this.a;
        if (jc9Var != null && this.s <= 0) {
            jc9Var.f0();
        }
        this.s--;
        bf9 bf9Var = this.e;
        bf9Var.h = 0;
        bf9Var.g = 0.0d;
        ByteBuffer byteBuffer = bf9Var.j;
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
        qra qraVar = this.g;
        return new RectF(0.0f, 0.0f, qraVar.a, qraVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = dsb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final jl4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        dsb dsbVar;
        jl4 jl4Var;
        nha nhaVar;
        int i;
        int j2;
        dsb dsbVar2;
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
        qra qraVar = this.g;
        GLES20.glViewport(0, 0, (int) qraVar.a, (int) qraVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            nha nhaVar2 = (nha) map.get(str);
            if (nhaVar2 != null) {
                GLES20.glUseProgram(nhaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = gte.c(this.x, gte.a(matrix));
                GLES20.glUniformMatrix4fv(nhaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(nhaVar2.d("texture"), 1);
                    GLES20.glUniform1i(nhaVar2.d("mask"), 0);
                    GLES20.glUniform1f(nhaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (dsbVar2 = this.D) != null) {
                        j2 = dsbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(nhaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (dsbVar = this.D) != null) {
                        j = dsbVar.c();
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
                if (z3 && !z2 && (nhaVar = (nha) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(nhaVar.a);
                    GLES20.glUniformMatrix4fv(nhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(nhaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(nhaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(nhaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    jm0 jm0Var = this.F.m;
                    if (jm0Var != null) {
                        i = jm0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(nhaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(nhaVar.d("mask"), 2);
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
                    jl4Var = new jl4(null, this.u, (byte) 14);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    jl4Var = new jl4(createBitmap, null, (byte) 14);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return jl4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            g8f.a();
        }
        return this.o;
    }

    public final int j() {
        dsb dsbVar = this.k;
        if (dsbVar != null) {
            return dsbVar.c();
        }
        return 0;
    }

    public final void k(rha rhaVar) {
        if (rhaVar == null) {
            return;
        }
        this.f.f(new s18(this, rhaVar, (byte) 0));
    }

    public final void l(t58 t58Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        ll8[] ll8VarArr;
        double d2;
        double d3;
        float atan2;
        ll8 ll8Var;
        float f;
        double d4;
        boolean z3;
        ll8 ll8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = t58Var;
        if (t58Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            g8f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                qra qraVar = this.g;
                GLES20.glViewport(0, 0, (int) qraVar.a, (int) qraVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    h11 h11Var = t58Var.e;
                    int i3 = 2;
                    nha nhaVar = (nha) map.get(h11Var.h(2));
                    if (nhaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(nhaVar.a);
                    dsb dsbVar = (dsb) this.j.get(Integer.valueOf(h11Var.k()));
                    if (dsbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        dsbVar = new dsb(BitmapFactory.decodeResource(a.b.getResources(), h11Var.k(), options));
                        this.j.put(Integer.valueOf(h11Var.k()), dsbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, dsbVar.c());
                    GLES20.glUniformMatrix4fv(nhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(nhaVar.d("texture"), 0);
                    bf9 bf9Var = this.e;
                    if (!z2) {
                        bf9Var.f = this.f.getScaleX();
                    } else {
                        bf9Var.f = 1.0f;
                    }
                    bf9 bf9Var2 = this.e;
                    bf9Var2.a = t58Var.d;
                    bf9Var2.b = t58Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = t58Var.e.a();
                    }
                    bf9Var2.c = a;
                    t58Var.e.getClass();
                    bf9Var2.d = 0.0f;
                    bf9Var2.e = t58Var.e.g();
                    Vector vector = t58Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = t58Var.b;
                        if (size == 1) {
                            ll8[] ll8VarArr2 = new ll8[vector2.size()];
                            vector2.toArray(ll8VarArr2);
                            ll8 ll8Var3 = ll8VarArr2[0];
                            float f8 = ((bf9Var2.a * bf9Var2.e) * 1.0f) / bf9Var2.f;
                            ll8Var3.getClass();
                            PointF pointF = new PointF((float) ll8Var3.a, (float) ll8Var3.b);
                            if (Math.abs(bf9Var2.d) > 0.0f) {
                                f6 = bf9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = bf9Var2.c;
                            bf9Var2.c();
                            bf9Var2.b(1);
                            bf9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            ll8[] ll8VarArr3 = new ll8[size2];
                            vector2.toArray(ll8VarArr3);
                            bf9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                ll8 ll8Var4 = ll8VarArr3[i4];
                                int i5 = i4 + 1;
                                ll8 ll8Var5 = ll8VarArr3[i5];
                                double a2 = ll8Var4.a(ll8Var5);
                                int i6 = size2;
                                double d6 = ll8Var5.a - ll8Var4.a;
                                int i7 = i3;
                                double d7 = ll8Var5.b - ll8Var4.b;
                                double d8 = ll8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - ll8Var4.c;
                                ll8 ll8Var6 = new ll8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(bf9Var2.d) > f10) {
                                    ll8[] ll8VarArr4 = ll8VarArr3;
                                    atan2 = bf9Var2.d;
                                    ll8VarArr = ll8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    ll8VarArr = ll8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((bf9Var2.a * d3) * bf9Var2.e) * 1.0d) / bf9Var2.f);
                                double max = Math.max(1.0f, bf9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    ll8Var = new ll8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    ll8Var = ll8Var6;
                                }
                                float min = Math.min(1.0f, bf9Var2.c * 1.15f);
                                boolean z4 = ll8Var4.d;
                                boolean z5 = ll8Var5.d;
                                ll8[] ll8VarArr5 = ll8VarArr;
                                int i8 = bf9Var2.h;
                                bf9Var2.b((int) Math.ceil((a2 - bf9Var2.g) / max));
                                ByteBuffer byteBuffer = bf9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < bf9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = bf9Var2.g;
                                ll8 ll8Var7 = new ll8(ll8Var4.a + (ll8Var.a * d12), ll8Var4.b + (ll8Var.b * d12), ll8Var4.c + (ll8Var.c * d12));
                                double d13 = d12;
                                ll8 ll8Var8 = ll8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = bf9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        ll8Var2 = ll8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        ll8 ll8Var9 = ll8Var8;
                                        boolean a3 = bf9Var2.a(new PointF((float) ll8Var8.a, (float) ll8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        ll8 ll8Var10 = new ll8(ll8Var9.a + (ll8Var.a * max), ll8Var9.b + (ll8Var.b * max), ll8Var9.c + (ll8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        ll8Var8 = ll8Var10;
                                        ll8Var5 = ll8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        ll8Var2 = ll8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    bf9Var2.b(1);
                                    bf9Var2.a(new PointF((float) ll8Var2.a, (float) ll8Var2.b), f2, f3, min, -1);
                                }
                                bf9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                ll8VarArr3 = ll8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        t58Var.a = bf9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = bf9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = bf9Var2.j;
                            if (byteBuffer2 != null && bf9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = bf9Var2.j.getFloat();
                                float f15 = bf9Var2.j.getFloat();
                                float f16 = bf9Var2.j.getFloat();
                                float f17 = bf9Var2.j.getFloat();
                                float f18 = bf9Var2.j.getFloat();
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
            jc9 jc9Var = this.a;
            if (jc9Var != null) {
                jc9Var.f0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final px m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        px pxVar = new px((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((jf9) this.a.b).b.b(UUID.randomUUID(), new u18(this, pxVar, (byte) 1));
        return pxVar;
    }

    public final void n(int r19, defpackage.t58 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w18.n(int, t58, float):void");
    }

    public final void o(int i, int i2, rha rhaVar, float f) {
        nha nhaVar;
        int currentColor;
        int i3;
        if (rhaVar != null) {
            h11 h11Var = this.i;
            g11 g11Var = rhaVar.a;
            if (g11Var != null && i == this.q) {
                h11Var = g11Var;
            }
            if (h11Var != null && this.f != null && (nhaVar = (nha) this.r.get(h11Var.h(0))) != null) {
                GLES20.glUseProgram(nhaVar.a);
                GLES20.glUniformMatrix4fv(nhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(nhaVar.d("texture"), 0);
                GLES20.glUniform1i(nhaVar.d("mask"), 1);
                nha.a(nhaVar.d("color"), yn2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (h11Var instanceof g11) {
                    GLES20.glUniform1i(nhaVar.d("type"), ((g11) h11Var).n());
                    int d = nhaVar.d("resolution");
                    qra qraVar = this.g;
                    GLES20.glUniform2f(d, qraVar.a, qraVar.b);
                    GLES20.glUniform2f(nhaVar.d("center"), rhaVar.b, rhaVar.c);
                    GLES20.glUniform2f(nhaVar.d("radius"), rhaVar.d, rhaVar.e);
                    GLES20.glUniform1f(nhaVar.d("thickness"), rhaVar.f);
                    GLES20.glUniform1f(nhaVar.d("rounding"), rhaVar.g);
                    GLES20.glUniform2f(nhaVar.d("middle"), rhaVar.i, rhaVar.j);
                    GLES20.glUniform1f(nhaVar.d("rotation"), rhaVar.h);
                    GLES20.glUniform1i(nhaVar.d("fill"), rhaVar.l ? 1 : 0);
                    GLES20.glUniform1f(nhaVar.d("arrowTriangleLength"), rhaVar.k);
                    GLES20.glUniform1i(nhaVar.d("composite"), 0);
                    int d2 = nhaVar.d("clear");
                    if (rhaVar == this.d) {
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
                g8f.a();
            }
        }
    }

    public final void p(px pxVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        jc9 jc9Var;
        dsb dsbVar;
        if (pxVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) pxVar.d);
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
                zd4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (pxVar.b && (dsbVar = this.D) != null) {
                j = dsbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) pxVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) pxVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (jc9Var = this.a) != null) {
                jc9Var.f0();
            }
            if (z && (file = (File) pxVar.d) != null) {
                file.delete();
                pxVar.d = null;
            }
        }
    }

    public final void q(h11 h11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = h11Var;
        if ((h11Var instanceof b11) && (bitmap = this.A) != null && this.F == null) {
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
            jf9 jf9Var = this.f;
            if (jf9Var != null && (c = jf9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            dsb dsbVar = this.z;
            if (dsbVar != null) {
                dsbVar.a(false);
            }
            this.z = new dsb(this.C);
        }
    }
}
