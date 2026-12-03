package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class zv2 extends e implements as7, tr5 {
    public qqb E;
    public xv2 F;
    public qqb G;
    public jg7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public yv2 P;
    public final ur5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public bf0 V;
    public FrameLayout W;
    public qfc X;
    public boolean Y;
    public boolean Z;
    public era a;
    public u87 a0;
    public cw3 b;
    public cw3 c;
    public cw3 d;
    public bf0 e;
    public TextView f;
    public TextView h;
    public pc0 n;
    public final stb r;
    public RadialProgressView s;
    public z81 w;
    public AnimatorSet x;
    public qqb y;

    public zv2(Bundle bundle, stb stbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = stbVar;
        this.Q = new ur5(0, true, true);
    }

    @Override
    public final void J(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void U() {
        pl.e3(new nv2(this, (byte) 0));
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        pl.e3(new Runnable() {
            @Override
            public final void run() {
                zv2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.l6));
        hashSet.add(Integer.valueOf(wtb.k6));
        hashSet.add(Integer.valueOf(wtb.H6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
    }

    public final String b0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
            return X1.phone;
        }
        return this.M;
    }

    public final void c0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new gf(this, (byte) 15));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        int i7;
        float f3;
        float f4;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.J;
        bra braVar = this.simpleActionBar;
        if (z) {
            braVar.setTitle(qf6.M0(2131748026, null));
        } else {
            braVar.setTitle(qf6.M0(2131751239, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv2(this));
        bra braVar2 = this.simpleActionBar;
        if (this.J) {
            i = 2131751710;
        } else {
            i = 2131745658;
        }
        this.a = braVar2.B(1, qf6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i8 = wtb.d6;
        stb stbVar = this.r;
        uub.h(i8, stbVar, frameLayout2);
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        bf0Var.setRoundRadius(pl.M(32.0f));
        FrameLayout frameLayout3 = this.W;
        bf0 bf0Var2 = this.e;
        int i9 = 3;
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(bf0Var2, sye.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        z81 z81Var = new z81(this, context, paint, (byte) 6);
        this.w = z81Var;
        FrameLayout frameLayout4 = this.W;
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(z81Var, sye.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pl.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.W;
        RadialProgressView radialProgressView2 = this.s;
        if (qf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, sye.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        uub.X(textView, wtb.G6, stbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (qf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(pl.o());
        FrameLayout frameLayout6 = this.W;
        TextView textView4 = this.f;
        boolean z2 = qf6.a0;
        if (z2) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i10 = i6 | 48;
        if (z2) {
            f = 0.0f;
        } else {
            f = 94.0f;
        }
        if (z2) {
            f2 = 94.0f;
        } else {
            f2 = 0.0f;
        }
        TextView l = op8.l(frameLayout6, textView4, sye.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = l;
        uub.X(l, wtb.A6, stbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (qf6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.W;
        TextView textView6 = this.h;
        boolean z3 = qf6.a0;
        if (z3) {
            i9 = 5;
        }
        int i11 = i9 | 48;
        if (z3) {
            f3 = 0.0f;
        } else {
            f3 = 94.0f;
        }
        if (z3) {
            f4 = 94.0f;
        } else {
            f4 = 0.0f;
        }
        frameLayout7.addView(textView6, sye.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        cw3 cw3Var = new cw3(context, qf6.M0(2131750646, null), false, false, -1, this.r);
        this.b = cw3Var;
        cw3Var.d.setImeOptions(5);
        uub.h(i8, stbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zv2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                zv2 zv2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        zv2Var.c.d.requestFocus();
                        bw3 bw3Var = zv2Var.c.d;
                        bw3Var.setSelection(bw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            zv2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            zv2Var.d.d.requestFocus();
                            zv2Var.d.d.setSelection(zv2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        zv2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.N);
        cw3 cw3Var2 = new cw3(context, qf6.M0(2131748775, null), false, false, -1, this.r);
        this.c = cw3Var2;
        cw3Var2.d.setImeOptions(5);
        uub.h(i8, stbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zv2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                zv2 zv2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        zv2Var.c.d.requestFocus();
                        bw3 bw3Var = zv2Var.c.d;
                        bw3Var.setSelection(bw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            zv2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            zv2Var.d.d.requestFocus();
                            zv2Var.d.d.setSelection(zv2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        zv2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.O);
        cw3 cw3Var3 = new cw3(context, qf6.M0(2131754388, null), true, true, getMessagesController().n4.F.f(), this.r);
        this.d = cw3Var3;
        uub.G(cw3Var3.d, wtb.Xc, stbVar);
        this.d.d.setImeOptions(6);
        uub.h(i8, stbVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final zv2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                zv2 zv2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        zv2Var.c.d.requestFocus();
                        bw3 bw3Var = zv2Var.c.d;
                        bw3Var.setSelection(bw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            zv2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            zv2Var.d.d.requestFocus();
                            zv2Var.d.d.setSelection(zv2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        zv2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            qqb qqbVar = new qqb(context, stbVar);
            this.y = qqbVar;
            qqbVar.o(2131232055, qf6.a0(null, null, 2131744034, X1.first_name), true);
            this.y.setBackground(wtb.K0(stbVar, true));
            qqb qqbVar2 = this.y;
            int i12 = wtb.v6;
            int i13 = wtb.u6;
            qqbVar2.g(i12, i13);
            final l79 l79Var = new l79(2131624135, pl.M(50.0f), pl.M(50.0f), false, null);
            this.y.e.setTranslationX(-pl.M(8.0f));
            this.y.e.setAnimation(l79Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final zv2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final l79 l79Var2 = l79Var;
                    TLRPC.User user = X1;
                    final zv2 zv2Var = this.b;
                    switch (b) {
                        case 0:
                            zv2Var.S = (byte) 1;
                            ur5 ur5Var = zv2Var.Q;
                            ur5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            ur5Var.n(z4, new sc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    l79 l79Var3 = l79Var2;
                                    zv2 zv2Var2 = zv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(86);
                                                zv2Var2.E.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(85);
                                                zv2Var2.y.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            l79Var2.I(0);
                            l79Var2.L(43);
                            zv2Var.y.e.d();
                            return;
                        default:
                            zv2Var.S = (byte) 2;
                            ur5 ur5Var2 = zv2Var.Q;
                            ur5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            ur5Var2.n(z5, new sc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    l79 l79Var3 = l79Var2;
                                    zv2 zv2Var2 = zv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(86);
                                                zv2Var2.E.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(85);
                                                zv2Var2.y.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            l79Var2.I(0);
                            l79Var2.L(43);
                            zv2Var.E.e.d();
                            return;
                    }
                }
            });
            qqb qqbVar3 = new qqb(context, stbVar);
            this.E = qqbVar3;
            qqbVar3.o(2131232055, qf6.a0(null, null, 2131743317, X1.first_name), false);
            this.E.setBackground(wtb.K0(stbVar, true));
            this.E.g(i12, i13);
            final l79 l79Var2 = new l79(2131623965, pl.M(50.0f), pl.M(50.0f), false, null);
            this.E.e.setTranslationX(-pl.M(8.0f));
            this.E.e.setAnimation(l79Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) {
                public final zv2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final l79 l79Var22 = l79Var2;
                    TLRPC.User user = X1;
                    final zv2 zv2Var = this.b;
                    switch (b) {
                        case 0:
                            zv2Var.S = (byte) 1;
                            ur5 ur5Var = zv2Var.Q;
                            ur5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            ur5Var.n(z4, new sc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    l79 l79Var3 = l79Var22;
                                    zv2 zv2Var2 = zv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(86);
                                                zv2Var2.E.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(85);
                                                zv2Var2.y.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            l79Var22.I(0);
                            l79Var22.L(43);
                            zv2Var.y.e.d();
                            return;
                        default:
                            zv2Var.S = (byte) 2;
                            ur5 ur5Var2 = zv2Var.Q;
                            ur5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            ur5Var2.n(z5, new sc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    l79 l79Var3 = l79Var22;
                                    zv2 zv2Var2 = zv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(86);
                                                zv2Var2.E.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!zv2Var2.Q.g()) {
                                                l79Var3.L(85);
                                                zv2Var2.y.e.d();
                                                return;
                                            }
                                            l79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            l79Var22.I(0);
                            l79Var22.L(43);
                            zv2Var.E.e.d();
                            return;
                    }
                }
            });
            this.V = new bf0(context);
            this.F = new xv2(this, context, stbVar);
            pc0 pc0Var = this.n;
            if (pc0Var == null) {
                pc0Var = new pc0(0, X1);
                this.n = pc0Var;
            }
            this.V.g(X1.photo, pc0Var);
            this.F.addView(this.V, sye.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(qf6.M0(2131745799, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(wtb.K0(stbVar, true));
            this.F.g(i12, i13);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            qqb qqbVar4 = new qqb(context, stbVar);
            this.G = qqbVar4;
            qqbVar4.o(2131231774, qf6.a0(null, null, 2131743316, new Object[0]), false);
            this.G.setBackground(wtb.K0(stbVar, true));
            this.G.g(i12, i13);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(pl.M(4.0f));
            this.G.setOnClickListener(new sc1(this, X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            k0();
        }
        qfc qfcVar = new qfc(this, new ca2(this, (byte) 10), new ev2(this, (byte) 1), null);
        this.X = qfcVar;
        qfcVar.y1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new dk1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.X, sye.e(-1, -1, 119));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final boolean d() {
        if (this.T != 1) {
            return true;
        }
        return false;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = ah7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().m2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = qe4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(arrayList, 1000, false, null, false);
            if (x != null) {
                X1.photo.photo_small = x.location;
            }
            if (x2 != null) {
                X1.photo.photo_big = x2.location;
            }
        } else {
            X1.photo = null;
            X1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().o1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(es7.c0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jg7 jg7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ah7.u5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                j0();
            }
        } else if (i == es7.f3 && (jg7Var = (jg7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(jg7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.U = (TLRPC.Photo) arrayList.get(0);
                k0();
            }
        }
    }

    public final void e0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.f1()));
            es7.f(this.currentAccount).k(es7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        ur5 ur5Var = this.Q;
        if (ur5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            so5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof cw1) {
                    cw1 cw1Var = (cw1) eVar;
                    e eVar2 = lastFragment;
                    if (cw1Var.a() == this.I && cw1Var.g4 == 0) {
                        cw1Var.sb(false, null);
                        int size2 = arrayList.size() - 1;
                        while (size2 >= 0) {
                            e eVar3 = eVar2;
                            if (arrayList.get(size2) != eVar3) {
                                ((e) arrayList.get(size2)).removeSelfFromStack();
                            }
                            size2--;
                            eVar2 = eVar3;
                        }
                        eVar2.finishFragment();
                    } else {
                        lastFragment = eVar2;
                    }
                }
                arrayList.add((e) fragmentStack.get(size));
                size--;
            }
        }
        if (inputFile == null && inputFile2 == null) {
            this.e.n(er5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                dda.B(this.currentAccount);
                tL_messageService.random_id = dda.D();
                tL_messageService.dialog_id = this.I;
                tL_messageService.unread = true;
                tL_messageService.out = true;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_messageService.from_id = tL_peerUser;
                tL_peerUser.user_id = getUserConfig().e();
                tL_messageService.flags |= 256;
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_messageService.peer_id = tL_peerUser2;
                tL_peerUser2.user_id = this.I;
                tL_messageService.date = getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = new TLRPC.TL_messageActionSuggestProfilePhoto();
                tL_messageService.action = tL_messageActionSuggestProfilePhoto;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                tL_messageActionSuggestProfilePhoto.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                tL_messageActionSuggestProfilePhoto.photo.sizes.add(photoSize2);
                tL_messageActionSuggestProfilePhoto.video = z;
                tL_messageActionSuggestProfilePhoto.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                u87 u87Var = new u87(this.currentAccount, tL_messageService, false, false);
                this.a0 = u87Var;
                arrayList2.add(u87Var);
                new ArrayList().add(tL_messageService);
                ah7.s1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, ur5Var);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            if (this.a0 == null && X1 != null) {
                if (inputFile2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                X1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                X1.photo = tL_userProfilePhoto;
                tL_userProfilePhoto.personal = true;
                tL_userProfilePhoto.photo_id = 0L;
                tL_userProfilePhoto.has_video = z2;
                if (photoSize != null) {
                    tL_userProfilePhoto.photo_small = photoSize.location;
                }
                if (photoSize2 != null) {
                    tL_userProfilePhoto.photo_big = photoSize2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(X1);
                getMessagesStorage().o1(arrayList3, null, false, true);
                getNotificationCenter().k(es7.c0, new Object[0]);
                es7 notificationCenter = getNotificationCenter();
                int i2 = ah7.u5;
                notificationCenter.k(2, 2);
            }
            h0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            i0(false, true);
        }
        k0();
    }

    public final void g0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation != null || inputFile != null) && tLObject != null) {
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
                TLRPC.UserFull Y1 = ah7.s1(this.currentAccount).Y1(this.I);
                if (Y1 != null) {
                    Y1.personal_photo = tL_photos_photo.photo;
                    Y1.flags |= 2097152;
                    getMessagesStorage().m2(Y1, true);
                }
                if (X1 != null) {
                    TLRPC.PhotoSize x = qe4.x(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize x2 = qe4.x(arrayList, 1000, false, null, false);
                    if (x != null && fileLocation != null) {
                        qe4.H(this.currentAccount);
                        File L = qe4.L(x, null, true, true);
                        qe4.H(this.currentAccount);
                        qe4.L(fileLocation, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String k = ep9.k(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        dr5.z().P(k, ep9.k(sb2, x.location.local_id, "@50_50"), er5.l(this.currentAccount, 1, X1));
                    }
                    if (x2 != null && fileLocation2 != null) {
                        qe4.H(this.currentAccount);
                        File L2 = qe4.L(x2, null, true, true);
                        qe4.H(this.currentAccount);
                        qe4.L(fileLocation2, null, true, true).renameTo(L2);
                    }
                    ue8.a(tL_photos_photo.photo, X1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(X1);
                    getMessagesStorage().o1(arrayList2, null, false, true);
                    getMessagesController().U0(this.I);
                    getNotificationCenter().k(es7.c0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            c41.b0(this).V(arrayList2, pl.U2(qf6.a0("UserCustomPhotoSeted", null, 2131743381, X1.first_name)), null, null).j();
                        } else {
                            c41.b0(this).V(arrayList2, pl.U2(qf6.a0("UserCustomPhotoSeted", null, 2131743381, X1.first_name)), null, null).j();
                        }
                    }
                }
                this.R = null;
                k0();
            }
        }
    }

    @Override
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override
    public final stb getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLRPC.TL_photos_uploadContactProfilePhoto tL_photos_uploadContactProfilePhoto = new TLRPC.TL_photos_uploadContactProfilePhoto();
        tL_photos_uploadContactProfilePhoto.user_id = getMessagesController().o1(this.I);
        if (inputFile != null) {
            tL_photos_uploadContactProfilePhoto.file = inputFile;
            tL_photos_uploadContactProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadContactProfilePhoto.video = inputFile2;
            int i2 = tL_photos_uploadContactProfilePhoto.flags;
            tL_photos_uploadContactProfilePhoto.video_start_ts = d;
            tL_photos_uploadContactProfilePhoto.flags = i2 | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadContactProfilePhoto.flags |= 32;
            tL_photos_uploadContactProfilePhoto.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tL_photos_uploadContactProfilePhoto.suggest = true;
            tL_photos_uploadContactProfilePhoto.flags |= 8;
        } else {
            tL_photos_uploadContactProfilePhoto.save = true;
            tL_photos_uploadContactProfilePhoto.flags |= 16;
        }
        getConnectionsManager().sendRequest(tL_photos_uploadContactProfilePhoto, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pl.e3(new tv2(zv2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void i0(boolean z, boolean z2) {
        if (this.s == null) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.x = animatorSet2;
            RadialProgressView radialProgressView = this.s;
            if (z) {
                radialProgressView.setVisibility(0);
                this.w.setVisibility(0);
                AnimatorSet animatorSet3 = this.x;
                RadialProgressView radialProgressView2 = this.s;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.w, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.w, property2, 0.0f));
            }
            this.x.setDuration(180L);
            this.x.addListener(new y7((byte) 24, this, z));
            this.x.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.s;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.s.setVisibility(0);
            this.w.setAlpha(1.0f);
            this.w.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.s.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.w.setVisibility(4);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.User X1;
        if (this.f != null && (X1 = getMessagesController().X1(Long.valueOf(this.I))) != null) {
            boolean isEmpty = TextUtils.isEmpty(b0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(qf6.M0(2131748153, null));
            } else {
                fc8 g = fc8.g();
                textView.setText(g.f("+" + b0()));
            }
            this.h.setText(qf6.d0(this.currentAccount, X1, null, null));
            if (this.R == null) {
                bf0 bf0Var = this.e;
                pc0 pc0Var = new pc0(0, X1);
                this.n = pc0Var;
                bf0Var.g(X1, pc0Var);
            }
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(er5.i(qe4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        pc0 pc0Var = this.n;
        if (pc0Var == null) {
            pc0Var = new pc0(0, X1);
            this.n = pc0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        bf0 bf0Var = this.e;
        if (fileLocation == null) {
            bf0Var.g(X1, pc0Var);
        } else {
            bf0Var.n(er5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.f3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = ah7.s1(this.currentAccount).Z3;
        this.L = sharedPreferences.getBoolean("dialog_bar_exception" + this.I, false);
        if (this.I != 0) {
            user = getMessagesController().X1(Long.valueOf(this.I));
        } else {
            user = null;
        }
        ur5 ur5Var = this.Q;
        if (ur5Var != null) {
            ur5Var.a = this;
            ur5Var.b = this;
        }
        this.H = ah7.s1(this.currentAccount).U0(this.I);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.f3);
        ur5 ur5Var = this.Q;
        if (ur5Var != null) {
            ur5Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.Q.i();
    }

    @Override
    public final void onResume() {
        super.onResume();
        j0();
        this.Q.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        TLRPC.User X1;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (X1 = getMessagesController().X1(Long.valueOf(this.I))) != null) {
                this.n.q(X1);
                this.e.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean x() {
        return false;
    }

    public zv2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new ur5(0, true, true);
    }
}
