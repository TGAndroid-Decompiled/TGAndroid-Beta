package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.opengl.Matrix;
import java.util.ArrayList;
public final class ycb {
    public final zcb a;
    public nbb d;
    public int f;
    public byte g;
    public float j;
    public float k;
    public final ArrayList b = new ArrayList();
    public int c = 0;
    public boolean e = false;
    public final float[] h = new float[16];
    public float[] i = new float[16];
    public boolean l = false;

    public ycb(zcb zcbVar) {
        this.a = zcbVar;
    }

    public final void a(int i) {
        this.b.add(new xcb(3, 0.0f, 0.0f, i, -1, 0.0f, null, null));
    }

    public final void b() {
        nbb nbbVar;
        boolean z = this.e;
        zcb zcbVar = this.a;
        if (!z) {
            int i = this.c;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                xcb xcbVar = (xcb) arrayList.get(this.c);
                boolean z2 = true;
                this.c++;
                int i2 = xcbVar.a;
                int i3 = xcbVar.e;
                float f = xcbVar.b;
                byte b = xcbVar.d;
                int F = g19.F(i2);
                if (F != 0) {
                    if (F != 1) {
                        if (F != 2) {
                            if (F != 3) {
                                if (F != 4) {
                                    if (F == 5) {
                                        if (f <= 0.0f) {
                                            z2 = false;
                                        }
                                        zcbVar.f = z2;
                                        b();
                                        return;
                                    }
                                    return;
                                }
                                this.l = true;
                                ddb ddbVar = xcbVar.g;
                                int i4 = zcb.N;
                                ValueAnimator valueAnimator = zcbVar.K;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    zcbVar.K = null;
                                }
                                RectF rectF = new RectF();
                                rectF.left = ddbVar.getX() - zcbVar.getX();
                                rectF.top = ddbVar.getY() - zcbVar.getY();
                                rectF.right = rectF.left + ddbVar.getWidth();
                                rectF.bottom = rectF.top + ddbVar.getHeight();
                                an.F2(ddbVar);
                                int childCount = zcbVar.getChildCount();
                                zcbVar.addView(ddbVar, tzg.e(64, 64, 17));
                                zcbVar.w.add(Integer.valueOf(i3));
                                zcbVar.x.put(Integer.valueOf(childCount), Integer.valueOf(i3));
                                zcbVar.y.put(Integer.valueOf(childCount), rectF);
                                zcbVar.J = childCount;
                                zcbVar.I = 0.0f;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                zcbVar.K = ofFloat;
                                ofFloat.addUpdateListener(new fga(zcbVar, (byte) 18));
                                zcbVar.K.addListener(new wcb(zcbVar, (byte) 0));
                                zcbVar.K.setDuration(b << 4);
                                zcbVar.K.setInterpolator(d93.h);
                                zcbVar.K.start();
                                return;
                            }
                            System.arraycopy(zcbVar.c, 0, this.h, 0, 16);
                            float f2 = xcbVar.f;
                            float[] fArr = new float[16];
                            Matrix.setIdentityM(fArr, 0);
                            if (f2 != 0.0f) {
                                Matrix.rotateM(fArr, 0, -f2, 0.0f, 0.0f, 1.0f);
                            }
                            if (i3 != 0) {
                                if (i3 != 1) {
                                    if (i3 != 2) {
                                        if (i3 != 3) {
                                            if (i3 == 4) {
                                                Matrix.rotateM(fArr, 0, 180.0f, 0.0f, 1.0f, 0.0f);
                                            }
                                        } else {
                                            Matrix.rotateM(fArr, 0, -90.0f, 1.0f, 0.0f, 0.0f);
                                        }
                                    } else {
                                        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
                                    }
                                } else {
                                    Matrix.rotateM(fArr, 0, -90.0f, 0.0f, 1.0f, 0.0f);
                                }
                            } else {
                                Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 1.0f, 0.0f);
                            }
                            this.i = fArr;
                            this.g = b;
                            this.f = b;
                            this.j = zcbVar.d;
                            this.k = zcbVar.e;
                            return;
                        }
                        this.f = b;
                        this.g = b;
                        return;
                    }
                    zcbVar.d = (xcbVar.c * 0.01f) + zcbVar.d;
                    zcbVar.e = (f * 0.01f) + zcbVar.e;
                    this.f = 1;
                    this.g = (byte) 1;
                    return;
                }
                p89 p89Var = xcbVar.h;
                if (p89Var != null) {
                    p89Var.run();
                }
                b();
                return;
            }
        }
        zcbVar.L = null;
        if (!this.e && (nbbVar = this.d) != null) {
            nbbVar.run();
        }
    }

    public final void c(float f, float f2) {
        this.b.add(new xcb(2, f, f2, 0, -1, 0.0f, null, null));
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        this.b.add(new xcb(6, f, 0.0f, 0, -1, 0.0f, null, null));
    }

    public final void e(ddb ddbVar, int i, float f) {
        this.b.add(new xcb(5, 0.0f, 0.0f, 32, i, f, ddbVar, null));
    }
}
