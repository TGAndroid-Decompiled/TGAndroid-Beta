package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class zz9 extends Dialog implements kv7, VoIPService.StateListener {
    public static zz9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final yua F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final cj2 H;
    public boolean H0;
    public final cj2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final hva K;
    public uz9 K0;
    public final t03 L;
    public final gz9 L0;
    public final fva M;
    public final gz9 M0;
    public final c8 N;
    public final gz9 N0;
    public final c8 O;
    public final gz9 O0;
    public final c8 P;
    public final oz9 P0;
    public final c8 Q;
    public sw5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final gz9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final ze2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final s83 e;
    public int e0;
    public final yz9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public jza l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final gz9 q0;
    public final j45 r;
    public Surface r0;
    public final wz9 s;
    public boolean s0;
    public float t0;
    public boolean u0;
    public boolean v0;
    public final RadialProgressView w;
    public boolean w0;
    public final TextView x;
    public float x0;
    public final View y;
    public ValueAnimator y0;
    public int z0;

    public zz9(LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        s83 s83Var = new s83();
        this.e = s83Var;
        j45 j45Var = new j45();
        this.r = j45Var;
        this.L = new t03(this);
        this.R = sw5.e;
        this.Z = new gz9(this, (byte) 6);
        this.h0 = bm.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new gz9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new gz9(this, (byte) 1);
        this.M0 = new gz9(this, (byte) 2);
        this.N0 = new gz9(this, (byte) 3);
        this.O0 = new gz9(this, (byte) 4);
        this.P0 = new oz9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = ze2Var;
        this.d = chat;
        ArrayList arrayList = ze2Var.f;
        if (!arrayList.isEmpty() && ((af2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((af2) arrayList.get(0)).c;
        }
        yz9 yz9Var = new yz9(this, launchActivity);
        this.f = yz9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new pz9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final zz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                zz9 zz9Var = this.b;
                switch (b) {
                    case 0:
                        gz9 gz9Var = zz9Var.Z;
                        if (zz9Var.g()) {
                            if (zz9Var.a0) {
                                zz9Var.a0 = false;
                                bm.r(gz9Var);
                                zz9Var.l(!zz9Var.W, true);
                                return;
                            }
                            zz9Var.a0 = true;
                            bm.g3(gz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (zz9Var.T) {
                            zz9Var.k(!zz9Var.n0, true);
                            return;
                        } else {
                            zz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        zz9Var.j();
                        zz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = zz9Var.a;
                        zz9Var.j();
                        if (zz9Var.v0) {
                            if (zz9Var.g()) {
                                zz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                zz9Var.m(true, true);
                                return;
                            } else {
                                if (zz9Var.S == zz9Var.h()) {
                                    zz9Var.m(true, true);
                                }
                                if (zz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        zz9Var.j();
                        sf5.g1(zz9Var.getContext(), new gz9(zz9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new qz9(this));
        frameLayout.addView(textureView, x2f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(bm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, x2f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(hp2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, x2f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        yz9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{hp2.o(-16777216, 204), hp2.o(-16777216, 102), 0}));
        yz9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.o(-16777216, 204), hp2.o(-16777216, 102), 0}));
        yz9Var.addView(view2);
        yua yuaVar = new yua(launchActivity, s83Var);
        this.F = yuaVar;
        yuaVar.setOccupyStatusBar(false);
        yuaVar.setForceSkipTouches(true);
        yuaVar.setTitleColor(-1);
        yuaVar.setSubtitleColor(hp2.o(-1, 179));
        yuaVar.c0(-1, false);
        yuaVar.b0(hp2.o(-1, 42), false);
        yuaVar.setBackButtonImage(2131231246);
        g55 g55Var = new g55();
        g55Var.a(-14933463);
        g55 g55Var2 = g55Var;
        if (Build.VERSION.SDK_INT >= 31) {
            wz9 wz9Var = new wz9(new qn9(yz9Var, (byte) 11));
            this.s = wz9Var;
            g55Var2 = wz9Var;
        }
        ?? tm0Var = new tm0(g55Var2, g55Var2, g55Var2);
        j45Var.i(yz9Var);
        tm0Var.j = j45Var;
        tm0Var.k = true;
        es esVar = new es(this, (byte) 6);
        xm0 xm0Var = new xm0(s83Var);
        xm0Var.e = new qn9(esVar, (byte) 12);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        yuaVar.a0 = tm0Var;
        yuaVar.b0 = xm0Var;
        yuaVar.B();
        hva hvaVar = new hva(launchActivity);
        this.K = hvaVar;
        hvaVar.setOnShownChanged(new jn0((byte) 24));
        yuaVar.setMenuOverlayProvider(new gh0(this, (byte) 6));
        eva D = yuaVar.D();
        D.a(1, 2131232439).setContentDescription(fi6.M0(2131754803, null));
        boolean W = bf2.W(chat);
        fva a = D.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(fi6.M0(2131754834, null));
        this.N = a.e(9, 2131232213, fi6.M0(2131742891, null));
        if (W) {
            i = 2131743039;
        } else {
            i = 2131742938;
        }
        this.O = a.e(10, 2131232126, fi6.M0(i, null));
        this.P = a.e(11, 2131232441, fi6.M0(2131742902, null));
        if (W) {
            i2 = 2131743035;
        } else {
            i2 = 2131742934;
        }
        c8 e = a.e(12, 2131232097, fi6.M0(i2, null));
        this.Q = e;
        int u0 = vxb.u0(vxb.k7, s83Var);
        e.d(u0, u0);
        yuaVar.setActionBarMenuOnItemClick(new sz9(this));
        yz9Var.addView(yuaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        es esVar2 = new es(this, (byte) 6);
        xm0 xm0Var2 = new xm0(s83Var);
        xm0Var2.e = new qn9(esVar2, (byte) 12);
        xm0Var2.d(0, 0);
        xm0Var2.c(0, 0);
        xm0Var2.b(0, 0);
        cj2 cj2Var = new cj2(launchActivity, 2131232445, tm0Var, xm0Var2, fi6.M0(2131742991, null));
        this.H = cj2Var;
        cj2Var.setOnClickListener(new View.OnClickListener(this) {
            public final zz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                zz9 zz9Var = this.b;
                switch (b) {
                    case 0:
                        gz9 gz9Var = zz9Var.Z;
                        if (zz9Var.g()) {
                            if (zz9Var.a0) {
                                zz9Var.a0 = false;
                                bm.r(gz9Var);
                                zz9Var.l(!zz9Var.W, true);
                                return;
                            }
                            zz9Var.a0 = true;
                            bm.g3(gz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (zz9Var.T) {
                            zz9Var.k(!zz9Var.n0, true);
                            return;
                        } else {
                            zz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        zz9Var.j();
                        zz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = zz9Var.a;
                        zz9Var.j();
                        if (zz9Var.v0) {
                            if (zz9Var.g()) {
                                zz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                zz9Var.m(true, true);
                                return;
                            } else {
                                if (zz9Var.S == zz9Var.h()) {
                                    zz9Var.m(true, true);
                                }
                                if (zz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        zz9Var.j();
                        sf5.g1(zz9Var.getContext(), new gz9(zz9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        es esVar3 = new es(this, (byte) 6);
        xm0 xm0Var3 = new xm0(s83Var);
        xm0Var3.e = new qn9(esVar3, (byte) 12);
        xm0Var3.d(0, 0);
        xm0Var3.c(0, 0);
        xm0Var3.b(0, 0);
        cj2 cj2Var2 = new cj2(launchActivity, 2131232834, tm0Var, xm0Var3, fi6.M0(2131742932, null));
        this.I = cj2Var2;
        cj2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final zz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                zz9 zz9Var = this.b;
                switch (b) {
                    case 0:
                        gz9 gz9Var = zz9Var.Z;
                        if (zz9Var.g()) {
                            if (zz9Var.a0) {
                                zz9Var.a0 = false;
                                bm.r(gz9Var);
                                zz9Var.l(!zz9Var.W, true);
                                return;
                            }
                            zz9Var.a0 = true;
                            bm.g3(gz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (zz9Var.T) {
                            zz9Var.k(!zz9Var.n0, true);
                            return;
                        } else {
                            zz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        zz9Var.j();
                        zz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = zz9Var.a;
                        zz9Var.j();
                        if (zz9Var.v0) {
                            if (zz9Var.g()) {
                                zz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                zz9Var.m(true, true);
                                return;
                            } else {
                                if (zz9Var.S == zz9Var.h()) {
                                    zz9Var.m(true, true);
                                }
                                if (zz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        zz9Var.j();
                        sf5.g1(zz9Var.getContext(), new gz9(zz9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        jz9 jz9Var = new jz9(hp2.o(hp2.k(vxb.v0(null, vxb.mh, false), -14933463), 191));
        xm0 xm0Var4 = new xm0(s83Var);
        xm0Var4.e = new qn9(jz9Var, (byte) 12);
        xm0Var4.d(0, 0);
        xm0Var4.c(0, 0);
        xm0Var4.b(0, 0);
        cj2 cj2Var3 = new cj2(launchActivity, 2131232444, tm0Var, xm0Var4, fi6.M0(2131742918, null));
        cj2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final zz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                zz9 zz9Var = this.b;
                switch (b) {
                    case 0:
                        gz9 gz9Var = zz9Var.Z;
                        if (zz9Var.g()) {
                            if (zz9Var.a0) {
                                zz9Var.a0 = false;
                                bm.r(gz9Var);
                                zz9Var.l(!zz9Var.W, true);
                                return;
                            }
                            zz9Var.a0 = true;
                            bm.g3(gz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (zz9Var.T) {
                            zz9Var.k(!zz9Var.n0, true);
                            return;
                        } else {
                            zz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        zz9Var.j();
                        zz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = zz9Var.a;
                        zz9Var.j();
                        if (zz9Var.v0) {
                            if (zz9Var.g()) {
                                zz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                zz9Var.m(true, true);
                                return;
                            } else {
                                if (zz9Var.S == zz9Var.h()) {
                                    zz9Var.m(true, true);
                                }
                                if (zz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        zz9Var.j();
                        sf5.g1(zz9Var.getContext(), new gz9(zz9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(cj2Var, x2f.o(104, 92));
        linearLayout.addView(cj2Var2, x2f.o(104, 92));
        linearLayout.addView(cj2Var3, x2f.o(104, 92));
        yz9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        yz9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        yz9Var.addView(hvaVar, new FrameLayout.LayoutParams(-1, -1));
        mz9 mz9Var = new mz9(this);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(yz9Var, mz9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getCallState() == 3) {
            z = true;
        } else {
            z = false;
        }
        this.v0 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.x0 = f;
        s();
    }

    public static int b(int i, Bitmap bitmap) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < i + 2; i5++) {
            for (int i6 = 0; i6 < 4; i6++) {
                int pixel = bitmap.getPixel(i6, i5);
                i2 += Color.red(pixel);
                i3 += Color.green(pixel);
                i4 += Color.blue(pixel);
            }
        }
        return Color.rgb(i2 / 8, i3 / 8, i4 / 8);
    }

    public static void o(de deVar) {
        deVar.k(vxb.v0(null, vxb.dh, false));
        deVar.show();
        deVar.p(vxb.v0(null, vxb.Wg, false));
    }

    public final void a(float f) {
        int i;
        int i2;
        this.o0 = f;
        int i3 = 0;
        if (f <= 0.0f) {
            i = 4;
        } else {
            i = 0;
        }
        yua yuaVar = this.F;
        yuaVar.setAlpha(f);
        yuaVar.setVisibility(i);
        LinearLayout linearLayout = this.G;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.U;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.E;
        view2.setAlpha(f2);
        int i4 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i4 <= 0) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
        if (i4 <= 0) {
            i3 = 4;
        }
        view2.setVisibility(i3);
    }

    public final AlertDialog$Builder c() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.e, getContext());
        alertDialog$Builder.a.J = vxb.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(vxb.Q(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = vxb.Wg;
        editTextBoldCursor.setTextColor(vxb.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(vxb.v0(null, vxb.Xg, false));
        editTextBoldCursor.setCursorColor(vxb.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, x2f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = ov7.x2;
        ze2 ze2Var = this.c;
        if (i == i5) {
            if (ze2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ze2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == ov7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == ze2Var.c) {
                s();
            }
        } else if (i == ov7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = bf2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743006;
                    } else {
                        i4 = 2131742873;
                    }
                    M0 = fi6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = o40.l(new StringBuilder(fi6.M0(2131751064, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743032;
                    } else {
                        i3 = 2131742924;
                    }
                    M0 = fi6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                de deVar = c.a;
                deVar.S = fi6.M0(2131742860, null);
                deVar.U = M0;
                c.j(fi6.M0(2131747473, null), null);
                c.i(new kz9(this, (byte) 1));
                try {
                    o(deVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == ov7.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        bm.r(this.q0);
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        uz9 uz9Var = this.K0;
        if (uz9Var != null) {
            uz9Var.dismiss();
        }
        gz9 gz9Var = new gz9(this, (byte) 0);
        yz9 yz9Var = this.f;
        zz9 zz9Var = yz9Var.P;
        zz9Var.H0 = true;
        zz9Var.u();
        if (!zz9Var.T && yz9Var.getHeight() != 0) {
            yz9Var.a(yz9Var.getHeight() - zz9Var.e0, 250L, gz9Var);
        } else {
            yz9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(gz9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        bm.r(this.q0);
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ov7.f(i).n(this, ov7.x2);
        ov7.f(i2).n(this, ov7.O0);
        ov7.f(i2).n(this, ov7.V);
        ov7.e().n(this, ov7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        gz9 gz9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(gz9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        sf5.p5 = false;
        ov7.e().k(ov7.G2, new Object[0]);
        ah5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        String o;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ij7 s1 = ij7.s1(i);
        String K = bf2.K(this.d, false);
        if (bf2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = a37.o(s1.P2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            ze2 ze2Var = this.c;
            exportgroupcallinvite.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new zr7(this, o, (byte) 17));
        } else if (!TextUtils.isEmpty(K)) {
            i(a37.o(s1.P2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ij7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new zr7(this, N0, (byte) 18));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (bm.R1() || this.S == h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean h() {
        float f = this.t0;
        if (f <= 0.0f) {
            f = 1.7777778f;
        }
        if (f >= 1.0f) {
            return true;
        }
        return false;
    }

    public final void i(String str, boolean z) {
        String str2;
        int i;
        if (!this.J0 && !TextUtils.isEmpty(str) && this.K0 == null) {
            if (z) {
                if (bf2.W(this.d)) {
                    i = 2131743034;
                } else {
                    i = 2131742926;
                }
                str2 = fi6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            uz9 uz9Var = new uz9(this, getContext(), str2, str);
            this.K0 = uz9Var;
            uz9Var.j2 = new fv8(this, (byte) 10);
            uz9Var.setOnDismissListener(new kz9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        gz9 gz9Var = this.q0;
        bm.r(gz9Var);
        if (this.T && this.n0 && !this.J0) {
            bm.g3(gz9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz9.k(boolean, boolean):void");
    }

    public final void l(boolean z, boolean z2) {
        float f;
        this.W = z;
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.X;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y = ofFloat;
                ofFloat.setDuration(250L);
                this.Y.setInterpolator(f73.f);
                this.Y.addUpdateListener(new iz9(this, (byte) 2));
                this.Y.addListener(new tz9(this, (byte) 0));
                this.Y.start();
                return;
            }
        }
        if (this.X != f) {
            this.X = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.T == z) {
            return;
        }
        this.T = z;
        this.a0 = false;
        bm.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        yz9 yz9Var = this.f;
        yz9Var.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2 && yz9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(f73.f);
            this.V.addUpdateListener(new iz9(this, (byte) 0));
            this.V.addListener(new tz9(this, (byte) 1));
            this.V.start();
        } else {
            n(f);
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.g0();
        rm0 rm0Var = (rm0) this.H.c;
        rm0Var.updateColors();
        rm0Var.invalidateSelf();
        rm0 rm0Var2 = (rm0) this.I.c;
        rm0Var2.updateColors();
        rm0Var2.invalidateSelf();
        u();
        a(this.o0);
        yz9 yz9Var = this.f;
        yz9Var.requestLayout();
        yz9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        hva hvaVar = this.K;
        if (hvaVar.I) {
            hvaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        eef fddVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        yz9 yz9Var = this.f;
        setContentView(yz9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = o21.a;
        attributes.flags = i | (-2147278464);
        bm.i2();
        bm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        yz9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        aef.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        hx8 hx8Var = new hx8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            fddVar = new hdd(window, hx8Var);
        } else if (i3 >= 30) {
            fddVar = new hdd(window, hx8Var);
        } else if (i3 >= 26) {
            fddVar = new fdd(window, hx8Var);
        } else {
            fddVar = new fdd(window, hx8Var);
        }
        fddVar.d();
        fddVar.f();
        t();
    }

    @Override
    public final void onStateChanged(int i) {
        if (i == 11) {
            dismiss();
        } else {
            p();
        }
    }

    public final void p() {
        boolean z;
        float f;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!this.u0 && (sharedInstance == null || sharedInstance.getCallState() != 3)) {
            z = false;
        } else {
            z = true;
        }
        if (this.v0 != z) {
            this.v0 = z;
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.x0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.y0 = ofFloat;
            ofFloat.setDuration(300L);
            this.y0.addUpdateListener(new iz9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        ze2 ze2Var = this.c;
        boolean z = ze2Var.w;
        c8 c8Var = this.P;
        if (z) {
            c8Var.setSubtext(bm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ze2Var.b.record_start_date, false, false));
            bm.g3(this.O0, 1000L);
            return;
        }
        c8Var.setSubtext(null);
    }

    public final void r() {
        int i;
        int i2;
        float f;
        boolean g = g();
        if (g) {
            i = 2131232836;
        } else {
            i = 2131232834;
        }
        if (!this.v0) {
            i2 = 2131742946;
        } else if (g) {
            i2 = 2131742914;
        } else {
            i2 = 2131742932;
        }
        String M0 = fi6.M0(i2, null);
        cj2 cj2Var = this.I;
        ((ImageView) cj2Var.b).setImageResource(i);
        ((TextView) cj2Var.d).setText(M0);
        cj2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) cj2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        cj2Var.setAlpha(f);
    }

    public final void s() {
        String str;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        ij7 s1 = ij7.s1(this.b.a);
        ze2 ze2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ze2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(ze2Var.b.title)) {
            str = ze2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        yua yuaVar = this.F;
        if (!TextUtils.equals(yuaVar.getTitle(), str)) {
            yuaVar.setTitle(str);
        }
        if (yuaVar.getTitleTextView() != null && (yuaVar.getTitleTextView().getRightDrawable() == null || this.w0 != ze2Var.w)) {
            this.w0 = ze2Var.w;
            yuaVar.getTitleTextView().i(null);
            yuaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        yuaVar.setSubtitle(fi6.G(ze2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = bf2.w(14, this.d);
        if (!bf2.t0(this.d) && !bf2.y(3, this.d)) {
            z = false;
        } else {
            z = true;
        }
        int i6 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.N.setVisibility(i);
        if (w) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.O.setVisibility(i2);
        if (w) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var = this.P;
        c8Var.setVisibility(i3);
        if (w) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
        if (w || z) {
            i6 = 0;
        }
        this.M.setVisibility(i6);
        if (ze2Var.w) {
            i5 = 2131742877;
        } else {
            i5 = 2131742902;
        }
        c8Var.setText(fi6.M0(i5, null));
        if (bf2.t0(this.d) || (bf2.N(this.d) && bf2.w(3, this.d))) {
            z2 = true;
        }
        cj2 cj2Var = this.H;
        ((ImageView) cj2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        cj2Var.setAlpha(f);
        bm.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        dn8 dn8Var;
        super.show();
        k5 k5Var = this.b;
        ov7.f(k5Var.a).a(this, ov7.x2);
        ov7.f(k5Var.a).a(this, ov7.O0);
        ov7.f(k5Var.a).a(this, ov7.V);
        ov7.e().a(this, ov7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        d0a d0aVar = d0a.w;
        if (d0aVar != null && (dn8Var = d0aVar.a) != null && dn8Var.g()) {
            d0a d0aVar2 = d0a.w;
            if (d0aVar2.a != null) {
                bn8 bn8Var = d0aVar2.e;
                d0aVar2.e = null;
                d0aVar2.b.a = null;
                d0aVar2.a.a(new qo9(d0aVar2, bn8Var, (byte) 3));
                bm.f3(new in6((byte) 22));
            }
        }
        sf5.p5 = true;
        ov7.e().k(ov7.G2, new Object[0]);
        ah5.k(this.a);
        this.f.O = true;
        v();
        s();
        bm.g3(this.M0, 15000L);
        bm.g3(this.N0, 2000L);
    }

    public final void t() {
        eef fddVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        hx8 hx8Var = new hx8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            fddVar = new hdd(window, hx8Var);
        } else if (i >= 30) {
            fddVar = new hdd(window, hx8Var);
        } else if (i >= 26) {
            fddVar = new fdd(window, hx8Var);
        } else {
            fddVar = new fdd(window, hx8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        fddVar.e(z);
        if (g() && !this.n0) {
            fddVar.a();
        } else {
            fddVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            yz9 yz9Var = this.f;
            if (yz9Var.isShown() && yz9Var.getAlpha() >= 1.0f && yz9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || yz9Var.g() <= 0)) {
                z = true;
                if (z != this.G0 || (findViewById = this.a.findViewById(16908290)) == null) {
                }
                this.G0 = z;
                if (z) {
                    i = 4;
                }
                findViewById.setVisibility(i);
                return;
            }
        }
        z = false;
        if (z != this.G0) {
        }
    }

    public final void v() {
        boolean z;
        u();
        if (this.r0 != null && !this.I0 && !this.J0 && this.f.isShown()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.s0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.s0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.P0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (this.s0 && sharedInstance2 != null) {
                this.s0 = false;
                sharedInstance2.setRtmpStreamVideoOutput(null, null);
                return;
            }
            this.s0 = false;
        }
    }

    @Override
    public final void onAudioSettingsChanged() {
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onCameraSwitch(boolean z) {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
