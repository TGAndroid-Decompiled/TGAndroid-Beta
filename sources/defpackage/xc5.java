package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public class xc5 extends FrameLayout implements hqb {
    public final rb0 E;
    public dd2 F;
    public TLRPC.GroupCallParticipant G;
    public TLRPC.User H;
    public TLRPC.Chat I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public int M;
    public k5 N;
    public boolean O;
    public boolean P;
    public byte Q;
    public long R;
    public final sc5 S;
    public final sc5 T;
    public int U;
    public final sc5 V;
    public final sc5 W;
    public final wc5 a;
    public boolean a0;
    public final de0 b;
    public boolean b0;
    public final qoa c;
    public boolean c0;
    public final qoa[] d;
    public final Drawable d0;
    public final qoa e;
    public AnimatorSet e0;
    public final m49 f;
    public float f0;
    public int g0;
    public final j49 h;
    public final j49 n;
    public final tl r;
    public final tl s;
    public ih5 w;
    public Drawable x;
    public final tc5 y;

    public xc5(Context context) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        int i3;
        int i4;
        float f5;
        float f6;
        int i5;
        int i6;
        int i7;
        int i8;
        float f7;
        float f8;
        int i9;
        float f9;
        float f10;
        this.d = new qoa[5];
        this.S = new Runnable(this) {
            public final xc5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xc5 xc5Var = this.b;
                switch (b) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        return;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        j49Var2.K(i11);
                        j49Var2.N(i11 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i10);
                        m49Var.d();
                        return;
                    case 2:
                        xc5Var.a(true, true);
                        return;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        return;
                    default:
                        xc5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final xc5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xc5 xc5Var = this.b;
                switch (b) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        return;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        j49Var2.K(i11);
                        j49Var2.N(i11 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i10);
                        m49Var.d();
                        return;
                    case 2:
                        xc5Var.a(true, true);
                        return;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        return;
                    default:
                        xc5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = pqb.ih;
        this.V = new Runnable(this) {
            public final xc5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xc5 xc5Var = this.b;
                switch (b) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        return;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        j49Var2.K(i11);
                        j49Var2.N(i11 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i10);
                        m49Var.d();
                        return;
                    case 2:
                        xc5Var.a(true, true);
                        return;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        return;
                    default:
                        xc5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final xc5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xc5 xc5Var = this.b;
                switch (b) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        return;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        j49Var2.K(i11);
                        j49Var2.N(i11 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i10);
                        m49Var.d();
                        return;
                    case 2:
                        xc5Var.a(true, true);
                        return;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        return;
                    default:
                        xc5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final xc5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xc5 xc5Var = this.b;
                switch (b) {
                    case 0:
                        xc5Var.n.N(0, null);
                        j49 j49Var = xc5Var.h;
                        j49Var.N(0, null);
                        xc5Var.f.setAnimation(j49Var);
                        return;
                    case 1:
                        m49 m49Var = xc5Var.f;
                        j49 j49Var2 = xc5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        j49Var2.K(i11);
                        j49Var2.N(i11 - 1, xc5Var.S);
                        m49Var.setAnimation(j49Var2);
                        j49Var2.H(i10);
                        m49Var.d();
                        return;
                    case 2:
                        xc5Var.a(true, true);
                        return;
                    case 3:
                        xc5Var.b0 = false;
                        xc5Var.a(true, true);
                        xc5Var.a.c(0.0d);
                        xc5Var.a0 = false;
                        return;
                    default:
                        xc5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(pqb.w0(null, pqb.Xg, false));
        this.E = new rb0((kqb) null);
        setClipChildren(false);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(24.0f));
        boolean z = sc6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i10 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 11.0f;
        }
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 0.0f;
        }
        addView(de0Var, que.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        tc5 tc5Var = new tc5(this, context);
        this.y = tc5Var;
        tc5Var.setSize(gl.M(26.0f));
        tc5Var.setProgressColor(-1);
        tc5Var.setNoProgress(false);
        boolean z2 = sc6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i11 = i2 | 48;
        if (z2) {
            f3 = 0.0f;
        } else {
            f3 = 11.0f;
        }
        if (z2) {
            f4 = 11.0f;
        } else {
            f4 = 0.0f;
        }
        addView(tc5Var, que.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        gl.U3(tc5Var, false, 1.0f, true, false);
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        nrb.W(qoaVar, pqb.eh, null);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        qoaVar.setDrawablePadding(gl.M(6.0f));
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        qoaVar.setGravity(i3 | 48);
        boolean z3 = sc6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i12 = i4 | 48;
        if (z3) {
            f5 = 54.0f;
        } else {
            f5 = 67.0f;
        }
        if (z3) {
            f6 = 67.0f;
        } else {
            f6 = 54.0f;
        }
        addView(qoaVar, que.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new tl(gl.M(20.0f), 9, qoaVar, false);
        this.s = new tl(gl.M(20.0f), 9, qoaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232829);
        this.d0 = drawable;
        nrb.x(this, drawable, pqb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            qoa[] qoaVarArr = this.d;
            if (i13 >= qoaVarArr.length) {
                break;
            }
            qoaVarArr[i13] = new uc5(this, context, i13);
            this.d[i13].setTextSize(15);
            qoa qoaVar2 = this.d[i13];
            if (sc6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            qoaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                nrb.W(this.d[i13], pqb.ih, null);
                qoa qoaVar3 = this.d[i13];
                boolean z4 = sc6.a0;
                if (z4) {
                    i9 = 5;
                } else {
                    i9 = 3;
                }
                int i14 = i9 | 48;
                if (z4) {
                    f9 = 54.0f;
                } else {
                    f9 = 67.0f;
                }
                if (z4) {
                    f10 = 67.0f;
                } else {
                    f10 = 54.0f;
                }
                addView(qoaVar3, que.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    nrb.W(this.d[i13], pqb.gh, null);
                    this.d[i13].k(sc6.M0(2131748623, null));
                } else if (i13 == 1) {
                    nrb.W(this.d[i13], pqb.hh, null);
                    this.d[i13].k(sc6.M0(2131744991, null));
                    this.d[i13].setDrawablePadding(gl.M(2.0f));
                } else if (i13 == 2) {
                    nrb.W(this.d[i13], pqb.jh, null);
                    this.d[i13].k(sc6.M0(2131743001, null));
                } else if (i13 == 3) {
                    nrb.W(this.d[i13], pqb.gh, null);
                    this.d[i13].k(sc6.M0(2131742573, null));
                }
                qoa qoaVar4 = this.d[i13];
                boolean z5 = sc6.a0;
                if (z5) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                int i15 = i8 | 48;
                if (z5) {
                    f7 = 54.0f;
                } else {
                    f7 = 67.0f;
                }
                if (z5) {
                    f8 = 67.0f;
                } else {
                    f8 = 54.0f;
                }
                addView(qoaVar4, que.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        qoa qoaVar5 = new qoa(context);
        this.e = qoaVar5;
        qoaVar5.setMaxLines(3);
        qoaVar5.setTextSize(15);
        nrb.W(qoaVar5, pqb.ih, null);
        qoaVar5.setVisibility(8);
        if (sc6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(qoaVar5, que.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        j49 j49Var = new j49(2131624332, gl.M(34.0f), gl.M(32.0f), true, null);
        this.h = j49Var;
        this.n = new j49(2131624044, gl.M(34.0f), gl.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(j49Var);
        hf0 f0 = pqb.f0(pqb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (sc6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, que.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new qb5(this, (byte) 3));
        this.a = new wc5(gl.M(26.0f), gl.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        qoa[] qoaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            qoaVarArr = this.d;
            if (i4 >= qoaVarArr.length) {
                break;
            }
            qoa qoaVar = qoaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            qoaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < qoaVarArr.length) {
                qoa qoaVar2 = qoaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = gl.M(-2.0f);
                }
                qoaVar2.setTranslationY(M2);
                qoa qoaVar3 = qoaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                qoaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < qoaVarArr.length) {
            qoa qoaVar4 = qoaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = gl.M(f);
            }
            qoaVar4.setTranslationY(M);
            qoa qoaVar5 = qoaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            qoaVar5.setAlpha(f2);
            i3++;
        }
    }

    public final boolean c() {
        long j = this.R;
        if (j > 0) {
            TLRPC.User user = this.H;
            if (user == null || user.id != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat chat = this.I;
        if (chat == null || chat.id != (-j)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float M;
        int i;
        if (this.O) {
            Paint paint = this.J;
            int alpha = paint.getAlpha();
            float f = this.f0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(68.0f);
            } else {
                i = 0;
            }
            float f2 = M;
            canvas2 = canvas;
            canvas2.drawLine(f2, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        de0 de0Var = this.b;
        int measuredWidth2 = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight2 = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        wc5 wc5Var = this.a;
        wc5Var.f();
        if (this.f0 == 0.0f) {
            wc5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        de0Var.setScaleX(wc5Var.b());
        de0Var.setScaleY(wc5Var.b());
        float b = wc5Var.b();
        tc5 tc5Var = this.y;
        tc5Var.setScaleX(b);
        tc5Var.setScaleY(wc5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.dd2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, dd2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = pqb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            m49 m49Var = this.f;
            m49Var.setColorFilter(porterDuffColorFilter);
            pqb.F1(m49Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public de0 getAvatarImageView() {
        return this.b;
    }

    public wc5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        qoa qoaVar = this.e;
        if (TextUtils.isEmpty(qoaVar.getText()) || !this.c0) {
            qoaVar = this.d[4];
        }
        if (qoaVar.getLineCount() > 1) {
            return gl.M(8.0f) + qoaVar.getTop() + qoaVar.getTextHeight();
        }
        return getMeasuredHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.G;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return y57.B1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        tl tlVar = this.s;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = this.r;
        if (tlVar2 != null) {
            tlVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            gl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        tl tlVar = this.s;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = this.r;
        if (tlVar2 != null) {
            tlVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742874;
            } else {
                i = 2131742937;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, sc6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        qoa[] qoaVarArr = this.d;
        if (z) {
            qoaVarArr[4].setTranslationY(0.0f);
        } else {
            qoaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        wc5 wc5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            sc5 sc5Var = this.W;
            if (z) {
                gl.r(sc5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            wc5Var.c(d);
            gl.e3(sc5Var, 500L);
            this.a0 = true;
            return;
        }
        wc5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        de0 de0Var = this.b;
        if (de0Var.getImageReceiver().R0 != z) {
            de0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        int i;
        int i2;
        int M;
        int M2;
        this.f0 = f;
        if (sc6.a0) {
            i = gl.M(53.0f);
        } else {
            i = -gl.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        qoa qoaVar = this.e;
        float f2 = 0.0f;
        qoa[] qoaVarArr = this.d;
        if (c && f > 0.0f) {
            if (sc6.a0) {
                M2 = -gl.M(53.0f);
            } else {
                M2 = gl.M(53.0f);
            }
            float f3 = 1.0f - f;
            qoaVar.setTranslationX(M2 * f3);
            qoaVar.setVisibility(0);
            qoaVar.setAlpha(f);
            qoaVarArr[4].setAlpha(f3);
            qoa qoaVar2 = qoaVarArr[4];
            boolean z2 = sc6.a0;
            int M3 = gl.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            qoaVar2.setTranslationX(M3 * f);
        } else {
            qoaVar.setVisibility(8);
            for (int i3 = 0; i3 < qoaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(qoaVarArr[4].getText()) && qoaVarArr[4].getLineCount() > 1) {
                    qoa qoaVar3 = qoaVarArr[i3];
                    int M4 = gl.M(92.0f);
                    if (sc6.a0) {
                        M = gl.M(48.0f);
                    } else {
                        M = gl.M(53.0f);
                    }
                    qoaVar3.h(M4, M);
                    qoaVarArr[i3].setFullAlpha(f);
                    qoaVarArr[i3].setTranslationX(0.0f);
                    qoaVarArr[i3].invalidate();
                } else {
                    qoa qoaVar4 = qoaVarArr[i3];
                    if (sc6.a0) {
                        i2 = gl.M(53.0f);
                    } else {
                        i2 = -gl.M(53.0f);
                    }
                    qoaVar4.setTranslationX(i2 * f);
                    qoaVarArr[i3].h(0, 0);
                }
            }
        }
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i4 == 0) {
            f2 = 1.0f;
        }
        this.b.setAlpha(f2);
        this.a.e(this, (this.b0 && i4 == 0) ? false : false);
        float f4 = 1.0f - f;
        m49 m49Var = this.f;
        m49Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        m49Var.setScaleX(f5);
        m49Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        qoa qoaVar;
        qoa[] qoaVarArr;
        qoa qoaVar2;
        try {
            this.J.setColor(pqb.w0(null, pqb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (qoaVar = this.e) != null && (qoaVarArr = this.d) != null && i < qoaVarArr.length && (qoaVar2 = qoaVarArr[i]) != null) {
                nrb.a0(qoaVar2);
                qoaVar.setTextColor(qoaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(xc5 xc5Var) {
    }
}
