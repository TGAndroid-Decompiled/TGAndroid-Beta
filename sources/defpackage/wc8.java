package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class wc8 extends FrameLayout implements xxb {
    public bj7 E;
    public byte F;
    public final RectF G;
    public final ayb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final ut1 f;
    public final wva h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final qgb x;
    public final gn y;

    public wc8(int i, long j, ayb aybVar, Context context) {
        super(context);
        boolean z;
        CharSequence r;
        long c;
        int i2;
        int i3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((ayb) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new qgb(this);
        this.y = new gn(320L, this, f73.h);
        this.G = new RectF();
        this.b = i;
        this.a = aybVar;
        long j2 = 0;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ut1 ut1Var = new ut1((byte) 2, context, this);
        this.f = ut1Var;
        this.r = new om(bm.M(17.0f), ut1Var);
        this.s = new om(bm.M(24.0f), ut1Var);
        ut1Var.setLeftDrawableOutside(true);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setTextColor(-1);
        ut1Var.setTextSize(20);
        ut1Var.setTypeface(bm.o());
        ut1Var.setWidthWrapContent(true);
        addView(ut1Var, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        wva wvaVar = new wva(context);
        this.h = wvaVar;
        wvaVar.setTextSize(14);
        wvaVar.setTextColor(-2130706433);
        wvaVar.setGravity(1);
        addView(wvaVar, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                r = "";
            } else {
                r = M0.title;
            }
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
            c = si3.c(M0);
            if (M0 != null) {
                j2 = si3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = glc.h(i).f();
            r = tlc.r(f);
            ad0Var.q(f);
            imageReceiver.U(f, ad0Var, null);
            c = si3.c(f);
            if (f != null) {
                j2 = si3.f(f.emoji_status);
            }
        }
        try {
            r = ry3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = mj7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = mj7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                wva wvaVar2 = this.h;
                int i4 = N0.participants_count;
                if (V) {
                    wvaVar2.l(ii6.H(',', "Subscribers", i4), false);
                } else {
                    wvaVar2.l(ii6.H(',', "Members", i4), false);
                }
            } else if (M02 != null && M02.participants_count > 0) {
                boolean V2 = bf2.V(M02);
                wva wvaVar3 = this.h;
                int i5 = M02.participants_count;
                if (V2) {
                    wvaVar3.l(ii6.H(',', "Subscribers", i5), false);
                } else {
                    wvaVar3.l(ii6.H(',', "Members", i5), false);
                }
            } else {
                boolean t0 = bf2.t0(M02);
                boolean V3 = bf2.V(M02);
                wva wvaVar4 = this.h;
                if (V3) {
                    if (t0) {
                        i3 = 2131752282;
                    } else {
                        i3 = 2131752293;
                    }
                    wvaVar4.l(ii6.M0(i3, null).toLowerCase(), false);
                } else {
                    if (t0) {
                        i2 = 2131748356;
                    } else {
                        i2 = 2131748359;
                    }
                    wvaVar4.l(ii6.M0(i2, null).toLowerCase(), false);
                }
            }
        } else {
            this.h.l(ii6.M0(2131747468, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        bj7 bj7Var;
        ayb aybVar = this.a;
        if (i >= 14) {
            cj7 cj7Var = mj7.s1(glc.t0).H3;
            if (cj7Var != null) {
                bj7Var = cj7Var.d(i);
            } else {
                bj7Var = null;
            }
            if (bj7Var != null) {
                int f = bj7Var.f();
                u0 = eyb.u0(eyb.j8[ad0.e(f)], aybVar);
                u02 = eyb.u0(eyb.k8[ad0.e(f)], aybVar);
            } else {
                long j = i;
                u0 = eyb.u0(eyb.j8[ad0.d(j)], aybVar);
                u02 = eyb.u0(eyb.k8[ad0.d(j)], aybVar);
            }
        } else {
            long j2 = i;
            u0 = eyb.u0(eyb.j8[ad0.d(j2)], aybVar);
            u02 = eyb.u0(eyb.k8[ad0.d(j2)], aybVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.v8));
        hashSet.add(Integer.valueOf(eyb.h6));
        hashSet.add(Integer.valueOf(eyb.ii));
        hashSet.add(Integer.valueOf(eyb.b8));
    }

    public void b(int i, boolean z) {
        bj7 d;
        cj7 cj7Var = mj7.s1(this.b).I3;
        if (cj7Var == null) {
            d = null;
        } else {
            d = cj7Var.d(i);
        }
        c(d, z);
    }

    public final void c(bj7 bj7Var, boolean z) {
        boolean o;
        this.E = bj7Var;
        ayb aybVar = this.a;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        ut1 ut1Var = this.f;
        wva wvaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (bj7Var != null) {
            int i = bj7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(yc8.A0(bj7Var.c(o))));
            }
            omVar2.k(Integer.valueOf(hp2.f(0.25f, bj7Var.m(eyb.I.o()), -1)));
            omVar.k(Integer.valueOf(hp2.f(0.25f, bj7Var.m(eyb.I.o()), -1)));
            int f = hp2.f(0.5f, bj7Var.m(o), bj7Var.n(o));
            int i2 = eyb.m8;
            if (!eyb.c1(eyb.u0(i2, aybVar))) {
                wvaVar.setTextColor(f);
            } else {
                wvaVar.setTextColor(eyb.z(o, eyb.u0(i2, aybVar), f, eyb.u0(eyb.b8, aybVar), f));
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = eyb.m8;
            if (bm.B(eyb.u0(i3, aybVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(eyb.u0(eyb.h6, aybVar)));
            } else if (bm.B(eyb.u0(i3, aybVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(eyb.p1(0.5f, eyb.u0(eyb.u8, aybVar))));
            } else {
                omVar3.k(Integer.valueOf(yc8.A0(eyb.u0(i3, aybVar))));
            }
            int i4 = eyb.ii;
            omVar2.k(Integer.valueOf(eyb.u0(i4, aybVar)));
            omVar.k(Integer.valueOf(eyb.u0(i4, aybVar)));
            wvaVar.setTextColor(eyb.u0(eyb.v8, aybVar));
            ut1Var.setTextColor(eyb.u0(eyb.u8, aybVar));
        }
        this.F = (byte) 0;
        this.x.c(bj7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        boolean o;
        int i;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar = this.w;
        if (i2 == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        ayb aybVar = this.a;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        bj7 bj7Var = this.E;
        if (bj7Var != null) {
            int i3 = bj7Var.a;
            if (i3 != 0) {
                omVar.k(Integer.valueOf(i3));
            } else {
                omVar.k(Integer.valueOf(yc8.A0(bj7Var.c(o))));
            }
        } else {
            int i4 = eyb.m8;
            if (bm.B(eyb.u0(i4, aybVar)) > 0.8f) {
                omVar.k(Integer.valueOf(eyb.u0(eyb.h6, aybVar)));
            } else if (bm.B(eyb.u0(i4, aybVar)) < 0.2f) {
                omVar.k(Integer.valueOf(eyb.p1(0.5f, eyb.v0(null, eyb.u8, false))));
            } else {
                omVar.k(Integer.valueOf(yc8.A0(eyb.v0(null, i4, false))));
            }
        }
        bj7 bj7Var2 = this.E;
        om omVar2 = this.s;
        if (bj7Var2 != null) {
            int e = bj7Var2.e(1, aybVar);
            boolean o2 = this.E.o(o);
            bj7 bj7Var3 = this.E;
            if (o2) {
                i = 4;
            } else {
                i = 2;
            }
            omVar2.k(Integer.valueOf(hp2.f(0.5f, e, bj7Var3.e(i, aybVar))));
        } else {
            omVar2.k(Integer.valueOf(eyb.u0(eyb.ii, aybVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int width = getWidth();
        RectF rectF = this.G;
        rectF.set((getWidth() - bm.M(86.0f)) / 2.0f, getHeight() - bm.M(168.0f), (bm.M(86.0f) + width) / 2.0f, getHeight() - bm.M(82.0f));
        p0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        if (this.n) {
            f = 18.0f;
        } else {
            f = 54.0f;
        }
        int M = bm.M(f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width2 = (rectF.width() / 2.0f) + bm.M(4.0f);
        if (this.n) {
            f2 = 22.0f;
        } else {
            f2 = 58.0f;
        }
        float M2 = bm.M(f2);
        canvas.drawRoundRect(rectF.centerX() - width2, rectF.centerY() - width2, rectF.centerX() + width2, rectF.centerY() + width2, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        boolean o;
        int j2;
        int[] iArr;
        om omVar = this.s;
        omVar.j(j, z2);
        omVar.m(z, z2);
        ayb aybVar = this.a;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        bj7 bj7Var = this.E;
        if (bj7Var != null) {
            int h = bj7Var.h(o);
            boolean o2 = this.E.o(o);
            bj7 bj7Var2 = this.E;
            if (o2) {
                if (o) {
                    iArr = bj7Var2.h;
                } else {
                    iArr = bj7Var2.g;
                }
                j2 = iArr[4];
            } else {
                j2 = bj7Var2.j(o);
            }
            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(eyb.u0(eyb.ii, aybVar)));
        }
        this.F = (byte) 2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.K();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override
    public final void updateColors() {
        om omVar;
        om omVar2;
        ut1 ut1Var;
        wva wvaVar;
        boolean o;
        int j;
        int[] iArr;
        int e;
        om omVar3 = this.w;
        if (omVar3 != null && (omVar = this.s) != null && (omVar2 = this.r) != null && (ut1Var = this.f) != null && (wvaVar = this.h) != null) {
            ayb aybVar = this.a;
            try {
                if (aybVar != null) {
                    o = aybVar.a();
                } else {
                    o = eyb.I.o();
                }
                bj7 bj7Var = this.E;
                if (bj7Var != null) {
                    int i = bj7Var.a;
                    if (i != 0) {
                        omVar3.k(Integer.valueOf(i));
                    } else {
                        omVar3.k(Integer.valueOf(yc8.A0(bj7Var.c(o))));
                    }
                    omVar2.k(Integer.valueOf(hp2.f(0.25f, this.E.m(eyb.I.o()), -1)));
                    byte b = this.F;
                    if (b == 1) {
                        int e2 = this.E.e(1, aybVar);
                        boolean o2 = this.E.o(o);
                        bj7 bj7Var2 = this.E;
                        if (o2) {
                            e = bj7Var2.e(4, aybVar);
                        } else {
                            e = bj7Var2.e(2, aybVar);
                        }
                        omVar.k(Integer.valueOf(hp2.f(0.5f, e2, e)));
                    } else {
                        bj7 bj7Var3 = this.E;
                        if (b == 2) {
                            int h = bj7Var3.h(o);
                            boolean o3 = this.E.o(o);
                            bj7 bj7Var4 = this.E;
                            if (o3) {
                                if (o) {
                                    iArr = bj7Var4.h;
                                } else {
                                    iArr = bj7Var4.g;
                                }
                                j = iArr[4];
                            } else {
                                j = bj7Var4.j(o);
                            }
                            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j)));
                        } else {
                            omVar.k(Integer.valueOf(hp2.f(0.25f, bj7Var3.m(eyb.I.o()), -1)));
                        }
                    }
                    int f = hp2.f(0.5f, this.E.m(o), this.E.n(o));
                    int i2 = eyb.m8;
                    if (!eyb.c1(eyb.u0(i2, aybVar))) {
                        wvaVar.setTextColor(f);
                    } else {
                        wvaVar.setTextColor(eyb.z(o, eyb.u0(i2, aybVar), f, eyb.u0(eyb.b8, aybVar), f));
                    }
                    ut1Var.setTextColor(-1);
                } else {
                    int i3 = eyb.m8;
                    if (bm.B(eyb.u0(i3, aybVar)) > 0.8f) {
                        omVar3.k(Integer.valueOf(eyb.u0(eyb.h6, aybVar)));
                    } else if (bm.B(eyb.u0(i3, aybVar)) < 0.2f) {
                        omVar3.k(Integer.valueOf(eyb.p1(0.5f, eyb.u0(eyb.u8, aybVar))));
                    } else {
                        omVar3.k(Integer.valueOf(yc8.A0(eyb.u0(i3, aybVar))));
                    }
                    int i4 = eyb.ii;
                    omVar.k(Integer.valueOf(eyb.u0(i4, aybVar)));
                    omVar2.k(Integer.valueOf(eyb.u0(i4, aybVar)));
                    wvaVar.setTextColor(eyb.u0(eyb.v8, aybVar));
                    ut1Var.setTextColor(eyb.u0(eyb.u8, aybVar));
                }
                invalidate();
            } catch (Exception e3) {
                cg4.g(e3, true);
            }
        }
    }
}
