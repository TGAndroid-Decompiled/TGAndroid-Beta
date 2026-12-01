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
public class ze5 extends FrameLayout implements xsb {
    public final bc0 E;
    public yd2 F;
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
    public final ue5 S;
    public final ue5 T;
    public int U;
    public final ue5 V;
    public final ue5 W;
    public final ye5 a;
    public boolean a0;
    public final ne0 b;
    public boolean b0;
    public final era c;
    public boolean c0;
    public final era[] d;
    public final Drawable d0;
    public final era e;
    public AnimatorSet e0;
    public final w69 f;
    public float f0;
    public int g0;
    public final t69 h;
    public final t69 n;
    public final tl r;
    public final tl s;
    public jj5 w;
    public Drawable x;
    public final ve5 y;

    public ze5(Context context) {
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
        this.d = new era[5];
        this.S = new Runnable(this) {
            public final ze5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ze5 ze5Var = this.b;
                switch (b) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        return;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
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
                        t69Var2.K(i11);
                        t69Var2.N(i11 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i10);
                        w69Var.d();
                        return;
                    case 2:
                        ze5Var.a(true, true);
                        return;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        return;
                    default:
                        ze5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final ze5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ze5 ze5Var = this.b;
                switch (b) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        return;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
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
                        t69Var2.K(i11);
                        t69Var2.N(i11 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i10);
                        w69Var.d();
                        return;
                    case 2:
                        ze5Var.a(true, true);
                        return;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        return;
                    default:
                        ze5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = etb.ih;
        this.V = new Runnable(this) {
            public final ze5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ze5 ze5Var = this.b;
                switch (b) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        return;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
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
                        t69Var2.K(i11);
                        t69Var2.N(i11 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i10);
                        w69Var.d();
                        return;
                    case 2:
                        ze5Var.a(true, true);
                        return;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        return;
                    default:
                        ze5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final ze5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ze5 ze5Var = this.b;
                switch (b) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        return;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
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
                        t69Var2.K(i11);
                        t69Var2.N(i11 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i10);
                        w69Var.d();
                        return;
                    case 2:
                        ze5Var.a(true, true);
                        return;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        return;
                    default:
                        ze5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final ze5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ze5 ze5Var = this.b;
                switch (b) {
                    case 0:
                        ze5Var.n.N(0, null);
                        t69 t69Var = ze5Var.h;
                        t69Var.N(0, null);
                        ze5Var.f.setAnimation(t69Var);
                        return;
                    case 1:
                        w69 w69Var = ze5Var.f;
                        t69 t69Var2 = ze5Var.n;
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
                        t69Var2.K(i11);
                        t69Var2.N(i11 - 1, ze5Var.S);
                        w69Var.setAnimation(t69Var2);
                        t69Var2.H(i10);
                        w69Var.d();
                        return;
                    case 2:
                        ze5Var.a(true, true);
                        return;
                    case 3:
                        ze5Var.b0 = false;
                        ze5Var.a(true, true);
                        ze5Var.a.c(0.0d);
                        ze5Var.a0 = false;
                        return;
                    default:
                        ze5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(etb.w0(null, etb.Xg, false));
        this.E = new bc0((atb) null);
        setClipChildren(false);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z = ue6.a0;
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
        addView(ne0Var, vxe.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        ve5 ve5Var = new ve5(this, context);
        this.y = ve5Var;
        ve5Var.setSize(gl.M(26.0f));
        ve5Var.setProgressColor(-1);
        ve5Var.setNoProgress(false);
        boolean z2 = ue6.a0;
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
        addView(ve5Var, vxe.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        gl.U3(ve5Var, false, 1.0f, true, false);
        era eraVar = new era(context);
        this.c = eraVar;
        cub.W(eraVar, etb.eh, null);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(16);
        eraVar.setDrawablePadding(gl.M(6.0f));
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        eraVar.setGravity(i3 | 48);
        boolean z3 = ue6.a0;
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
        addView(eraVar, vxe.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new tl(gl.M(20.0f), 9, eraVar, false);
        this.s = new tl(gl.M(20.0f), 9, eraVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232830);
        this.d0 = drawable;
        cub.x(this, drawable, etb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            era[] eraVarArr = this.d;
            if (i13 >= eraVarArr.length) {
                break;
            }
            eraVarArr[i13] = new we5(this, context, i13);
            this.d[i13].setTextSize(15);
            era eraVar2 = this.d[i13];
            if (ue6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            eraVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                cub.W(this.d[i13], etb.ih, null);
                era eraVar3 = this.d[i13];
                boolean z4 = ue6.a0;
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
                addView(eraVar3, vxe.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    cub.W(this.d[i13], etb.gh, null);
                    this.d[i13].k(ue6.M0(2131748623, null));
                } else if (i13 == 1) {
                    cub.W(this.d[i13], etb.hh, null);
                    this.d[i13].k(ue6.M0(2131744989, null));
                    this.d[i13].setDrawablePadding(gl.M(2.0f));
                } else if (i13 == 2) {
                    cub.W(this.d[i13], etb.jh, null);
                    this.d[i13].k(ue6.M0(2131742999, null));
                } else if (i13 == 3) {
                    cub.W(this.d[i13], etb.gh, null);
                    this.d[i13].k(ue6.M0(2131742498, null));
                }
                era eraVar4 = this.d[i13];
                boolean z5 = ue6.a0;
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
                addView(eraVar4, vxe.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        era eraVar5 = new era(context);
        this.e = eraVar5;
        eraVar5.setMaxLines(3);
        eraVar5.setTextSize(15);
        cub.W(eraVar5, etb.ih, null);
        eraVar5.setVisibility(8);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(eraVar5, vxe.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        t69 t69Var = new t69(2131624332, gl.M(34.0f), gl.M(32.0f), true, null);
        this.h = t69Var;
        this.n = new t69(2131624044, gl.M(34.0f), gl.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(t69Var);
        rf0 f0 = etb.f0(etb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (ue6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, vxe.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new sd5(this, (byte) 3));
        this.a = new ye5(gl.M(26.0f), gl.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        era[] eraVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            eraVarArr = this.d;
            if (i4 >= eraVarArr.length) {
                break;
            }
            era eraVar = eraVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            eraVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < eraVarArr.length) {
                era eraVar2 = eraVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = gl.M(-2.0f);
                }
                eraVar2.setTranslationY(M2);
                era eraVar3 = eraVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                eraVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < eraVarArr.length) {
            era eraVar4 = eraVarArr[i3];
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
            eraVar4.setTranslationY(M);
            era eraVar5 = eraVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            eraVar5.setAlpha(f2);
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
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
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
        ne0 ne0Var = this.b;
        int measuredWidth2 = (ne0Var.getMeasuredWidth() / 2) + ne0Var.getLeft();
        int measuredHeight2 = (ne0Var.getMeasuredHeight() / 2) + ne0Var.getTop();
        ye5 ye5Var = this.a;
        ye5Var.f();
        if (this.f0 == 0.0f) {
            ye5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        ne0Var.setScaleX(ye5Var.b());
        ne0Var.setScaleY(ye5Var.b());
        float b = ye5Var.b();
        ve5 ve5Var = this.y;
        ve5Var.setScaleX(b);
        ve5Var.setScaleY(ye5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.yd2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, yd2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = etb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            w69 w69Var = this.f;
            w69Var.setColorFilter(porterDuffColorFilter);
            etb.F1(w69Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public ne0 getAvatarImageView() {
        return this.b;
    }

    public ye5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        era eraVar = this.e;
        if (TextUtils.isEmpty(eraVar.getText()) || !this.c0) {
            eraVar = this.d[4];
        }
        if (eraVar.getLineCount() > 1) {
            return gl.M(8.0f) + eraVar.getTop() + eraVar.getTextHeight();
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
        return z77.B1(groupCallParticipant.peer);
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
                i = 2131742872;
            } else {
                i = 2131742935;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        era[] eraVarArr = this.d;
        if (z) {
            eraVarArr[4].setTranslationY(0.0f);
        } else {
            eraVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ye5 ye5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            ue5 ue5Var = this.W;
            if (z) {
                gl.r(ue5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            ye5Var.c(d);
            gl.e3(ue5Var, 500L);
            this.a0 = true;
            return;
        }
        ye5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        ne0 ne0Var = this.b;
        if (ne0Var.getImageReceiver().R0 != z) {
            ne0Var.getImageReceiver().v0(z, true);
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
        if (ue6.a0) {
            i = gl.M(53.0f);
        } else {
            i = -gl.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        era eraVar = this.e;
        float f2 = 0.0f;
        era[] eraVarArr = this.d;
        if (c && f > 0.0f) {
            if (ue6.a0) {
                M2 = -gl.M(53.0f);
            } else {
                M2 = gl.M(53.0f);
            }
            float f3 = 1.0f - f;
            eraVar.setTranslationX(M2 * f3);
            eraVar.setVisibility(0);
            eraVar.setAlpha(f);
            eraVarArr[4].setAlpha(f3);
            era eraVar2 = eraVarArr[4];
            boolean z2 = ue6.a0;
            int M3 = gl.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            eraVar2.setTranslationX(M3 * f);
        } else {
            eraVar.setVisibility(8);
            for (int i3 = 0; i3 < eraVarArr.length; i3++) {
                if (!TextUtils.isEmpty(eraVarArr[4].getText()) && eraVarArr[4].getLineCount() > 1) {
                    era eraVar3 = eraVarArr[i3];
                    int M4 = gl.M(92.0f);
                    if (ue6.a0) {
                        M = gl.M(48.0f);
                    } else {
                        M = gl.M(53.0f);
                    }
                    eraVar3.h(M4, M);
                    eraVarArr[i3].setFullAlpha(f);
                    eraVarArr[i3].setTranslationX(0.0f);
                    eraVarArr[i3].invalidate();
                } else {
                    era eraVar4 = eraVarArr[i3];
                    if (ue6.a0) {
                        i2 = gl.M(53.0f);
                    } else {
                        i2 = -gl.M(53.0f);
                    }
                    eraVar4.setTranslationX(i2 * f);
                    eraVarArr[i3].h(0, 0);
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
        w69 w69Var = this.f;
        w69Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        w69Var.setScaleX(f5);
        w69Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        era eraVar;
        era[] eraVarArr;
        era eraVar2;
        try {
            this.J.setColor(etb.w0(null, etb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (eraVar = this.e) != null && (eraVarArr = this.d) != null && i < eraVarArr.length && (eraVar2 = eraVarArr[i]) != null) {
                cub.a0(eraVar2);
                eraVar.setTextColor(eraVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(ze5 ze5Var) {
    }
}
