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
public final class yx2 extends e implements r18, ez5 {
    public b3c H;
    public wx2 I;
    public b3c J;
    public no7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public xx2 S;
    public final fz5 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public xf0 Y;
    public FrameLayout Z;
    public c3b a;
    public qsc a0;
    public nz3 b;
    public boolean b0;
    public nz3 c;
    public boolean c0;
    public nz3 d;
    public ug7 d0;
    public xf0 e;
    public TextView f;
    public TextView h;
    public ld0 n;
    public final f6c r;
    public RadialProgressView s;
    public ea1 w;
    public AnimatorSet x;
    public b3c y;

    public yx2(Bundle bundle, f6c f6cVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = f6cVar;
        this.T = new fz5(0, true, true);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void M(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void a0() {
        cm.f3(new mx2(this, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.f6));
        hashSet.add(Integer.valueOf(j6c.e6));
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        cm.f3(new Runnable() {
            @Override
            public final void run() {
                yx2.this.m0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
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
        this.simpleActionBar.setBackButtonImage(2131231248);
        boolean z = this.M;
        z2b z2bVar = this.simpleActionBar;
        if (z) {
            z2bVar.setTitle(on6.M0(2131747958, null));
        } else {
            z2bVar.setTitle(on6.M0(2131751241, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ux2(this));
        z2b z2bVar2 = this.simpleActionBar;
        if (this.M) {
            i = 2131751712;
        } else {
            i = 2131745550;
        }
        this.a = z2bVar2.B(1, on6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i8 = j6c.X5;
        f6c f6cVar = this.r;
        m7c.h(i8, f6cVar, frameLayout2);
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.setRoundRadius(cm.M(32.0f));
        FrameLayout frameLayout3 = this.Z;
        xf0 xf0Var2 = this.e;
        int i9 = 3;
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(xf0Var2, zdf.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        ea1 ea1Var = new ea1(this, context, paint, (byte) 5);
        this.w = ea1Var;
        FrameLayout frameLayout4 = this.Z;
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(ea1Var, zdf.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cm.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.Z;
        RadialProgressView radialProgressView2 = this.s;
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, zdf.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        p0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        m7c.X(textView, j6c.A6, f6cVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(cm.o());
        FrameLayout frameLayout6 = this.Z;
        TextView textView4 = this.f;
        boolean z2 = on6.a0;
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
        TextView l = wz8.l(frameLayout6, textView4, zdf.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = l;
        m7c.X(l, j6c.u6, f6cVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (on6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.Z;
        TextView textView6 = this.h;
        boolean z3 = on6.a0;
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
        frameLayout7.addView(textView6, zdf.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        nz3 nz3Var = new nz3(context, on6.M0(2131750648, null), false, false, -1, this.r);
        this.b = nz3Var;
        nz3Var.d.setImeOptions(5);
        m7c.h(i8, f6cVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final yx2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                yx2 yx2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        yx2Var.c.d.requestFocus();
                        mz3 mz3Var = yx2Var.c.d;
                        mz3Var.setSelection(mz3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            yx2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            yx2Var.d.d.requestFocus();
                            yx2Var.d.d.setSelection(yx2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        yx2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.Q);
        nz3 nz3Var2 = new nz3(context, on6.M0(2131748714, null), false, false, -1, this.r);
        this.c = nz3Var2;
        nz3Var2.d.setImeOptions(5);
        m7c.h(i8, f6cVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final yx2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                yx2 yx2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        yx2Var.c.d.requestFocus();
                        mz3 mz3Var = yx2Var.c.d;
                        mz3Var.setSelection(mz3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            yx2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            yx2Var.d.d.requestFocus();
                            yx2Var.d.d.setSelection(yx2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        yx2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.R);
        nz3 nz3Var3 = new nz3(context, on6.M0(2131754388, null), true, true, getMessagesController().q4.H.f(), this.r);
        this.d = nz3Var3;
        m7c.G(nz3Var3.d, j6c.Rc, f6cVar);
        this.d.d.setImeOptions(6);
        m7c.h(i8, f6cVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final yx2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                yx2 yx2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        yx2Var.c.d.requestFocus();
                        mz3 mz3Var = yx2Var.c.d;
                        mz3Var.setSelection(mz3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            yx2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            yx2Var.d.d.requestFocus();
                            yx2Var.d.d.setSelection(yx2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        yx2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.M) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
            b3c b3cVar = new b3c(context, f6cVar);
            this.y = b3cVar;
            b3cVar.o(2131232061, on6.a0(null, null, 2131743918, X1.first_name), true);
            this.y.setBackground(j6c.J0(f6cVar, true));
            b3c b3cVar2 = this.y;
            int i12 = j6c.p6;
            int i13 = j6c.o6;
            b3cVar2.g(i12, i13);
            final bi9 bi9Var = new bi9(2131624152, cm.M(50.0f), cm.M(50.0f), false, null);
            this.y.e.setTranslationX(-cm.M(8.0f));
            this.y.e.setAnimation(bi9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final yx2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final bi9 bi9Var2 = bi9Var;
                    TLRPC.User user = X1;
                    final yx2 yx2Var = this.b;
                    switch (b) {
                        case 0:
                            yx2Var.V = (byte) 1;
                            fz5 fz5Var = yx2Var.T;
                            fz5Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            fz5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    bi9 bi9Var3 = bi9Var2;
                                    yx2 yx2Var2 = yx2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(86);
                                                yx2Var2.H.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(85);
                                                yx2Var2.y.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            bi9Var2.I(0);
                            bi9Var2.L(43);
                            yx2Var.y.e.d();
                            return;
                        default:
                            yx2Var.V = (byte) 2;
                            fz5 fz5Var2 = yx2Var.T;
                            fz5Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            fz5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    bi9 bi9Var3 = bi9Var2;
                                    yx2 yx2Var2 = yx2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(86);
                                                yx2Var2.H.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(85);
                                                yx2Var2.y.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            bi9Var2.I(0);
                            bi9Var2.L(43);
                            yx2Var.H.e.d();
                            return;
                    }
                }
            });
            b3c b3cVar3 = new b3c(context, f6cVar);
            this.H = b3cVar3;
            b3cVar3.o(2131232061, on6.a0(null, null, 2131743201, X1.first_name), false);
            this.H.setBackground(j6c.J0(f6cVar, true));
            this.H.g(i12, i13);
            final bi9 bi9Var2 = new bi9(2131623965, cm.M(50.0f), cm.M(50.0f), false, null);
            this.H.e.setTranslationX(-cm.M(8.0f));
            this.H.e.setAnimation(bi9Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final yx2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final bi9 bi9Var22 = bi9Var2;
                    TLRPC.User user = X1;
                    final yx2 yx2Var = this.b;
                    switch (b) {
                        case 0:
                            yx2Var.V = (byte) 1;
                            fz5 fz5Var = yx2Var.T;
                            fz5Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            fz5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    bi9 bi9Var3 = bi9Var22;
                                    yx2 yx2Var2 = yx2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(86);
                                                yx2Var2.H.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(85);
                                                yx2Var2.y.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            bi9Var22.I(0);
                            bi9Var22.L(43);
                            yx2Var.y.e.d();
                            return;
                        default:
                            yx2Var.V = (byte) 2;
                            fz5 fz5Var2 = yx2Var.T;
                            fz5Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            fz5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    bi9 bi9Var3 = bi9Var22;
                                    yx2 yx2Var2 = yx2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(86);
                                                yx2Var2.H.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!yx2Var2.T.g()) {
                                                bi9Var3.L(85);
                                                yx2Var2.y.e.d();
                                                return;
                                            }
                                            bi9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            bi9Var22.I(0);
                            bi9Var22.L(43);
                            yx2Var.H.e.d();
                            return;
                    }
                }
            });
            this.Y = new xf0(context);
            this.I = new wx2(this, context, f6cVar);
            ld0 ld0Var = this.n;
            if (ld0Var == null) {
                ld0Var = new ld0(0, X1);
                this.n = ld0Var;
            }
            this.Y.g(X1.photo, ld0Var);
            this.I.addView(this.Y, zdf.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(on6.M0(2131745691, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(j6c.J0(f6cVar, true));
            this.I.g(i12, i13);
            this.I.setOnClickListener(new b0(this, context, X1, (byte) 26));
            b3c b3cVar4 = new b3c(context, f6cVar);
            this.J = b3cVar4;
            b3cVar4.o(2131231779, on6.a0(null, null, 2131743200, new Object[0]), false);
            this.J.setBackground(j6c.J0(f6cVar, true));
            this.J.g(i12, i13);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(cm.M(4.0f));
            this.J.setOnClickListener(new wd1(this, X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.L);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = Y1.fallback_photo;
                }
            }
            r0();
        }
        qsc qscVar = new qsc(this, new ob2(this, (byte) 10), new wf1(this, (byte) 29), null);
        this.a0 = qscVar;
        qscVar.y1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new kl1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.a0, zdf.e(-1, -1, 119));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.k3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        no7 no7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ep7.z5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                q0();
            }
        } else if (i == v18.h3 && (no7Var = (no7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(no7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.X = (TLRPC.Photo) arrayList.get(0);
                r0();
            }
        }
    }

    @Override
    public final boolean f() {
        if (this.W != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override
    public final f6c getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final String i0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
            return X1.phone;
        }
        return this.P;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.L);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new uf(this, (byte) 15));
    }

    public final void k0(TLRPC.User user) {
        this.U = null;
        o0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = ep7.s1(this.currentAccount).Y1(this.L);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().p2(Y1, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = kj4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(arrayList, 1000, false, null, false);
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
        getMessagesStorage().q1(arrayList2, null, false, true);
        r0();
        getNotificationCenter().k(v18.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void l0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.f1()));
            v18.f(this.currentAccount).k(v18.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void m0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        fz5 fz5Var = this.T;
        if (fz5Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            aw5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof zw1) {
                    zw1 zw1Var = (zw1) eVar;
                    e eVar2 = lastFragment;
                    if (zw1Var.a() == this.L && zw1Var.j4 == 0) {
                        zw1Var.wb(false, null);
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
            this.e.m(qy5.e(this.U), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.L)));
            if (this.W == 2) {
                p0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                noa.B(this.currentAccount);
                tL_messageService.random_id = noa.D();
                tL_messageService.dialog_id = this.L;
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
                tL_peerUser2.user_id = this.L;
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
                ug7 ug7Var = new ug7(this.currentAccount, tL_messageService, false, false);
                this.d0 = ug7Var;
                arrayList2.add(ug7Var);
                new ArrayList().add(tL_messageService);
                ep7.s1(this.currentAccount).A5(0, this.L, arrayList2);
                getMessagesController().s4.put(tL_messageService.local_id, fz5Var);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
            if (this.d0 == null && X1 != null) {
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
                getMessagesStorage().q1(arrayList3, null, false, true);
                getNotificationCenter().k(v18.e0, new Object[0]);
                v18 notificationCenter = getNotificationCenter();
                int i2 = ep7.z5;
                notificationCenter.k(2, 2);
            }
            o0(this.U, photoSize2.location, inputFile, inputFile2, videoSize, d, this.W);
            p0(false, true);
        }
        r0();
    }

    public final void n0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation != null || inputFile != null) && tLObject != null) {
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
                TLRPC.UserFull Y1 = ep7.s1(this.currentAccount).Y1(this.L);
                if (Y1 != null) {
                    Y1.personal_photo = tL_photos_photo.photo;
                    Y1.flags |= 2097152;
                    getMessagesStorage().p2(Y1, true);
                }
                if (X1 != null) {
                    TLRPC.PhotoSize x = kj4.x(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize x2 = kj4.x(arrayList, 1000, false, null, false);
                    if (x != null && fileLocation != null) {
                        kj4.H(this.currentAccount);
                        File L = kj4.L(x, null, true, true);
                        kj4.H(this.currentAccount);
                        kj4.L(fileLocation, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String h = cyb.h(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        py5.z().P(h, cyb.h(sb2, x.location.local_id, "@50_50"), qy5.l(this.currentAccount, 1, X1));
                    }
                    if (x2 != null && fileLocation2 != null) {
                        kj4.H(this.currentAccount);
                        File L2 = kj4.L(x2, null, true, true);
                        kj4.H(this.currentAccount);
                        kj4.L(fileLocation2, null, true, true).renameTo(L2);
                    }
                    cp8.a(tL_photos_photo.photo, X1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(X1);
                    getMessagesStorage().q1(arrayList2, null, false, true);
                    getMessagesController().U0(this.L);
                    getNotificationCenter().k(v18.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            d51.b0(this).V(arrayList2, cm.V2(on6.a0("UserCustomPhotoSeted", null, 2131743265, X1.first_name)), null, null).j();
                        } else {
                            d51.b0(this).V(arrayList2, cm.V2(on6.a0("UserCustomPhotoSeted", null, 2131743265, X1.first_name)), null, null).j();
                        }
                    }
                }
                this.U = null;
                r0();
            }
        }
    }

    public final void o0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLRPC.TL_photos_uploadContactProfilePhoto tL_photos_uploadContactProfilePhoto = new TLRPC.TL_photos_uploadContactProfilePhoto();
        tL_photos_uploadContactProfilePhoto.user_id = getMessagesController().o1(this.L);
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
                cm.f3(new sx2(yx2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v18.h3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
        this.O = sharedPreferences.getBoolean("dialog_bar_exception" + this.L, false);
        if (this.L != 0) {
            user = getMessagesController().X1(Long.valueOf(this.L));
        } else {
            user = null;
        }
        fz5 fz5Var = this.T;
        if (fz5Var != null) {
            fz5Var.a = this;
            fz5Var.b = this;
        }
        this.K = ep7.s1(this.currentAccount).U0(this.L);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.h3);
        fz5 fz5Var = this.T;
        if (fz5Var != null) {
            fz5Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.T.i();
    }

    @Override
    public final void onResume() {
        super.onResume();
        q0();
        this.T.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        TLRPC.User X1;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (X1 = getMessagesController().X1(Long.valueOf(this.L))) != null) {
                this.n.q(X1);
                this.e.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(boolean z, boolean z2) {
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
            this.x.addListener(new a8((byte) 23, this, z));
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

    public final void q0() {
        TLRPC.User X1;
        if (this.f != null && (X1 = getMessagesController().X1(Long.valueOf(this.L))) != null) {
            boolean isEmpty = TextUtils.isEmpty(i0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(on6.M0(2131748085, null));
            } else {
                om8 g = om8.g();
                textView.setText(g.f("+" + i0()));
            }
            this.h.setText(on6.d0(this.currentAccount, X1, null, null));
            if (this.U == null) {
                xf0 xf0Var = this.e;
                ld0 ld0Var = new ld0(0, X1);
                this.n = ld0Var;
                xf0Var.g(X1, ld0Var);
            }
        }
    }

    public final void r0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.X) != null) {
            this.Y.m(qy5.i(kj4.x(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        ld0 ld0Var = this.n;
        if (ld0Var == null) {
            ld0Var = new ld0(0, X1);
            this.n = ld0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        xf0 xf0Var = this.e;
        if (fileLocation == null) {
            xf0Var.g(X1, ld0Var);
        } else {
            xf0Var.m(qy5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.L)));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public yx2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new fz5(0, true, true);
    }
}
