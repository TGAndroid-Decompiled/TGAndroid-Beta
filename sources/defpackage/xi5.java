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
public class xi5 extends FrameLayout implements h0c {
    public final ad0 E;
    public ze2 F;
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
    public final si5 S;
    public final si5 T;
    public int U;
    public final si5 V;
    public final si5 W;
    public final wi5 a;
    public boolean a0;
    public final mf0 b;
    public boolean b0;
    public final xxa c;
    public boolean c0;
    public final xxa[] d;
    public final Drawable d0;
    public final xxa e;
    public AnimatorSet e0;
    public final fd9 f;
    public float f0;
    public int g0;
    public final cd9 h;
    public final cd9 n;
    public final om r;
    public final om s;
    public hn5 w;
    public Drawable x;
    public final ti5 y;

    public xi5(Context context) {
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
        this.d = new xxa[5];
        this.S = new Runnable(this) {
            public final xi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xi5 xi5Var = this.b;
                switch (b) {
                    case 0:
                        xi5Var.n.O(0, null);
                        cd9 cd9Var = xi5Var.h;
                        cd9Var.O(0, null);
                        xi5Var.f.setAnimation(cd9Var);
                        return;
                    case 1:
                        fd9 fd9Var = xi5Var.f;
                        cd9 cd9Var2 = xi5Var.n;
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
                        cd9Var2.L(i11);
                        cd9Var2.O(i11 - 1, xi5Var.S);
                        fd9Var.setAnimation(cd9Var2);
                        cd9Var2.I(i10);
                        fd9Var.d();
                        return;
                    case 2:
                        xi5Var.a(true, true);
                        return;
                    case 3:
                        xi5Var.b0 = false;
                        xi5Var.a(true, true);
                        xi5Var.a.c(0.0d);
                        xi5Var.a0 = false;
                        return;
                    default:
                        xi5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final xi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xi5 xi5Var = this.b;
                switch (b) {
                    case 0:
                        xi5Var.n.O(0, null);
                        cd9 cd9Var = xi5Var.h;
                        cd9Var.O(0, null);
                        xi5Var.f.setAnimation(cd9Var);
                        return;
                    case 1:
                        fd9 fd9Var = xi5Var.f;
                        cd9 cd9Var2 = xi5Var.n;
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
                        cd9Var2.L(i11);
                        cd9Var2.O(i11 - 1, xi5Var.S);
                        fd9Var.setAnimation(cd9Var2);
                        cd9Var2.I(i10);
                        fd9Var.d();
                        return;
                    case 2:
                        xi5Var.a(true, true);
                        return;
                    case 3:
                        xi5Var.b0 = false;
                        xi5Var.a(true, true);
                        xi5Var.a.c(0.0d);
                        xi5Var.a0 = false;
                        return;
                    default:
                        xi5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = p0c.ah;
        this.V = new Runnable(this) {
            public final xi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xi5 xi5Var = this.b;
                switch (b) {
                    case 0:
                        xi5Var.n.O(0, null);
                        cd9 cd9Var = xi5Var.h;
                        cd9Var.O(0, null);
                        xi5Var.f.setAnimation(cd9Var);
                        return;
                    case 1:
                        fd9 fd9Var = xi5Var.f;
                        cd9 cd9Var2 = xi5Var.n;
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
                        cd9Var2.L(i11);
                        cd9Var2.O(i11 - 1, xi5Var.S);
                        fd9Var.setAnimation(cd9Var2);
                        cd9Var2.I(i10);
                        fd9Var.d();
                        return;
                    case 2:
                        xi5Var.a(true, true);
                        return;
                    case 3:
                        xi5Var.b0 = false;
                        xi5Var.a(true, true);
                        xi5Var.a.c(0.0d);
                        xi5Var.a0 = false;
                        return;
                    default:
                        xi5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final xi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xi5 xi5Var = this.b;
                switch (b) {
                    case 0:
                        xi5Var.n.O(0, null);
                        cd9 cd9Var = xi5Var.h;
                        cd9Var.O(0, null);
                        xi5Var.f.setAnimation(cd9Var);
                        return;
                    case 1:
                        fd9 fd9Var = xi5Var.f;
                        cd9 cd9Var2 = xi5Var.n;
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
                        cd9Var2.L(i11);
                        cd9Var2.O(i11 - 1, xi5Var.S);
                        fd9Var.setAnimation(cd9Var2);
                        cd9Var2.I(i10);
                        fd9Var.d();
                        return;
                    case 2:
                        xi5Var.a(true, true);
                        return;
                    case 3:
                        xi5Var.b0 = false;
                        xi5Var.a(true, true);
                        xi5Var.a.c(0.0d);
                        xi5Var.a0 = false;
                        return;
                    default:
                        xi5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final xi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                xi5 xi5Var = this.b;
                switch (b) {
                    case 0:
                        xi5Var.n.O(0, null);
                        cd9 cd9Var = xi5Var.h;
                        cd9Var.O(0, null);
                        xi5Var.f.setAnimation(cd9Var);
                        return;
                    case 1:
                        fd9 fd9Var = xi5Var.f;
                        cd9 cd9Var2 = xi5Var.n;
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
                        cd9Var2.L(i11);
                        cd9Var2.O(i11 - 1, xi5Var.S);
                        fd9Var.setAnimation(cd9Var2);
                        cd9Var2.I(i10);
                        fd9Var.d();
                        return;
                    case 2:
                        xi5Var.a(true, true);
                        return;
                    case 3:
                        xi5Var.b0 = false;
                        xi5Var.a(true, true);
                        xi5Var.a.c(0.0d);
                        xi5Var.a0 = false;
                        return;
                    default:
                        xi5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(p0c.v0(null, p0c.Pg, false));
        this.E = new ad0((k0c) null);
        setClipChildren(false);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = wi6.a0;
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
        addView(mf0Var, n6f.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        ti5 ti5Var = new ti5(this, context);
        this.y = ti5Var;
        ti5Var.setSize(bm.M(26.0f));
        ti5Var.setProgressColor(-1);
        ti5Var.setNoProgress(false);
        boolean z2 = wi6.a0;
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
        addView(ti5Var, n6f.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        bm.X3(ti5Var, false, 1.0f, true, false);
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        r1c.W(xxaVar, p0c.Wg, null);
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(16);
        xxaVar.setDrawablePadding(bm.M(6.0f));
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xxaVar.setGravity(i3 | 48);
        boolean z3 = wi6.a0;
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
        addView(xxaVar, n6f.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new om(bm.M(20.0f), 9, xxaVar, false);
        this.s = new om(bm.M(20.0f), 9, xxaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232841);
        this.d0 = drawable;
        r1c.x(this, drawable, p0c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            xxa[] xxaVarArr = this.d;
            if (i13 >= xxaVarArr.length) {
                break;
            }
            xxaVarArr[i13] = new ui5(this, context, i13);
            this.d[i13].setTextSize(15);
            xxa xxaVar2 = this.d[i13];
            if (wi6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            xxaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                r1c.W(this.d[i13], p0c.ah, null);
                xxa xxaVar3 = this.d[i13];
                boolean z4 = wi6.a0;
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
                addView(xxaVar3, n6f.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    r1c.W(this.d[i13], p0c.Yg, null);
                    this.d[i13].k(wi6.M0(2131748546, null));
                } else if (i13 == 1) {
                    r1c.W(this.d[i13], p0c.Zg, null);
                    this.d[i13].k(wi6.M0(2131744826, null));
                    this.d[i13].setDrawablePadding(bm.M(2.0f));
                } else if (i13 == 2) {
                    r1c.W(this.d[i13], p0c.bh, null);
                    this.d[i13].k(wi6.M0(2131742830, null));
                } else if (i13 == 3) {
                    r1c.W(this.d[i13], p0c.Yg, null);
                    this.d[i13].k(wi6.M0(2131742324, null));
                }
                xxa xxaVar4 = this.d[i13];
                boolean z5 = wi6.a0;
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
                addView(xxaVar4, n6f.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        xxa xxaVar5 = new xxa(context);
        this.e = xxaVar5;
        xxaVar5.setMaxLines(3);
        xxaVar5.setTextSize(15);
        r1c.W(xxaVar5, p0c.ah, null);
        xxaVar5.setVisibility(8);
        if (wi6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(xxaVar5, n6f.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        cd9 cd9Var = new cd9(2131624334, bm.M(34.0f), bm.M(32.0f), true, null);
        this.h = cd9Var;
        this.n = new cd9(2131624046, bm.M(34.0f), bm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(cd9Var);
        tx9 d0 = p0c.d0(p0c.v0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (wi6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, n6f.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new uf5(this, (byte) 6));
        this.a = new wi5(bm.M(26.0f), bm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        xxa[] xxaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            xxaVarArr = this.d;
            if (i4 >= xxaVarArr.length) {
                break;
            }
            xxa xxaVar = xxaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            xxaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < xxaVarArr.length) {
                xxa xxaVar2 = xxaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = bm.M(-2.0f);
                }
                xxaVar2.setTranslationY(M2);
                xxa xxaVar3 = xxaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                xxaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < xxaVarArr.length) {
            xxa xxaVar4 = xxaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = bm.M(f);
            }
            xxaVar4.setTranslationY(M);
            xxa xxaVar5 = xxaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            xxaVar5.setAlpha(f2);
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
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(68.0f);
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
        mf0 mf0Var = this.b;
        int measuredWidth2 = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight2 = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        wi5 wi5Var = this.a;
        wi5Var.f();
        if (this.f0 == 0.0f) {
            wi5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        mf0Var.setScaleX(wi5Var.b());
        mf0Var.setScaleY(wi5Var.b());
        float b = wi5Var.b();
        ti5 ti5Var = this.y;
        ti5Var.setScaleX(b);
        ti5Var.setScaleY(wi5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.ze2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, ze2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = p0c.v0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            fd9 fd9Var = this.f;
            fd9Var.setColorFilter(porterDuffColorFilter);
            p0c.F1(fd9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public mf0 getAvatarImageView() {
        return this.b;
    }

    public wi5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        xxa xxaVar = this.e;
        if (TextUtils.isEmpty(xxaVar.getText()) || !this.c0) {
            xxaVar = this.d[4];
        }
        if (xxaVar.getLineCount() > 1) {
            return bm.M(8.0f) + xxaVar.getTop() + xxaVar.getTextHeight();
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
        return fc7.F1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        om omVar = this.s;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.r;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            bm.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        om omVar = this.s;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.r;
        if (omVar2 != null) {
            omVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742703;
            } else {
                i = 2131742766;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, wi6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        xxa[] xxaVarArr = this.d;
        if (z) {
            xxaVarArr[4].setTranslationY(0.0f);
        } else {
            xxaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        wi5 wi5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            si5 si5Var = this.W;
            if (z) {
                bm.r(si5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            wi5Var.c(d);
            bm.h3(si5Var, 500L);
            this.a0 = true;
            return;
        }
        wi5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        mf0 mf0Var = this.b;
        if (mf0Var.getImageReceiver().R0 != z) {
            mf0Var.getImageReceiver().t0(z, true);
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
        if (wi6.a0) {
            i = bm.M(53.0f);
        } else {
            i = -bm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        xxa xxaVar = this.e;
        float f2 = 0.0f;
        xxa[] xxaVarArr = this.d;
        if (c && f > 0.0f) {
            if (wi6.a0) {
                M2 = -bm.M(53.0f);
            } else {
                M2 = bm.M(53.0f);
            }
            float f3 = 1.0f - f;
            xxaVar.setTranslationX(M2 * f3);
            xxaVar.setVisibility(0);
            xxaVar.setAlpha(f);
            xxaVarArr[4].setAlpha(f3);
            xxa xxaVar2 = xxaVarArr[4];
            boolean z2 = wi6.a0;
            int M3 = bm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            xxaVar2.setTranslationX(M3 * f);
        } else {
            xxaVar.setVisibility(8);
            for (int i3 = 0; i3 < xxaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(xxaVarArr[4].getText()) && xxaVarArr[4].getLineCount() > 1) {
                    xxa xxaVar3 = xxaVarArr[i3];
                    int M4 = bm.M(92.0f);
                    if (wi6.a0) {
                        M = bm.M(48.0f);
                    } else {
                        M = bm.M(53.0f);
                    }
                    xxaVar3.h(M4, M);
                    xxaVarArr[i3].setFullAlpha(f);
                    xxaVarArr[i3].setTranslationX(0.0f);
                    xxaVarArr[i3].invalidate();
                } else {
                    xxa xxaVar4 = xxaVarArr[i3];
                    if (wi6.a0) {
                        i2 = bm.M(53.0f);
                    } else {
                        i2 = -bm.M(53.0f);
                    }
                    xxaVar4.setTranslationX(i2 * f);
                    xxaVarArr[i3].h(0, 0);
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
        fd9 fd9Var = this.f;
        fd9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        fd9Var.setScaleX(f5);
        fd9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        xxa xxaVar;
        xxa[] xxaVarArr;
        xxa xxaVar2;
        try {
            this.J.setColor(p0c.v0(null, p0c.Pg, false));
            int i = this.g0;
            if (i >= 0 && (xxaVar = this.e) != null && (xxaVarArr = this.d) != null && i < xxaVarArr.length && (xxaVar2 = xxaVarArr[i]) != null) {
                r1c.a0(xxaVar2);
                xxaVar.setTextColor(xxaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(xi5 xi5Var) {
    }
}
