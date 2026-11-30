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
public final class vu9 extends Dialog implements hq7, VoIPService.StateListener {
    public static vu9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final cpa F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final bh2 H;
    public boolean H0;
    public final bh2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final mpa K;
    public qu9 K0;
    public final ny2 L;
    public final cu9 L0;
    public final kpa M;
    public final cu9 M0;
    public final a8 N;
    public final cu9 N0;
    public final a8 O;
    public final cu9 O0;
    public final a8 P;
    public final ku9 P0;
    public final a8 Q;
    public os5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final cu9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final ed2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final j63 e;
    public int e0;
    public final uu9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public pta l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final cu9 q0;
    public final n05 r;
    public Surface r0;
    public final su9 s;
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

    public vu9(LaunchActivity launchActivity, k5 k5Var, ed2 ed2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        j63 j63Var = new j63();
        this.e = j63Var;
        n05 n05Var = new n05();
        this.r = n05Var;
        this.L = new ny2(this);
        this.R = os5.e;
        this.Z = new cu9(this, (byte) 6);
        this.h0 = hl.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new cu9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new cu9(this, (byte) 1);
        this.M0 = new cu9(this, (byte) 2);
        this.N0 = new cu9(this, (byte) 3);
        this.O0 = new cu9(this, (byte) 4);
        this.P0 = new ku9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = ed2Var;
        this.d = chat;
        ArrayList arrayList = ed2Var.f;
        if (!arrayList.isEmpty() && ((fd2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((fd2) arrayList.get(0)).c;
        }
        uu9 uu9Var = new uu9(this, launchActivity);
        this.f = uu9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new lu9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final vu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                vu9 vu9Var = this.b;
                switch (b) {
                    case 0:
                        cu9 cu9Var = vu9Var.Z;
                        if (vu9Var.g()) {
                            if (vu9Var.a0) {
                                vu9Var.a0 = false;
                                hl.r(cu9Var);
                                vu9Var.l(!vu9Var.W, true);
                                return;
                            }
                            vu9Var.a0 = true;
                            hl.e3(cu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (vu9Var.T) {
                            vu9Var.k(!vu9Var.n0, true);
                            return;
                        } else {
                            vu9Var.m(true, true);
                            return;
                        }
                    case 1:
                        vu9Var.j();
                        vu9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = vu9Var.a;
                        vu9Var.j();
                        if (vu9Var.v0) {
                            if (vu9Var.g()) {
                                vu9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hl.P1()) {
                                vu9Var.m(true, true);
                                return;
                            } else {
                                if (vu9Var.S == vu9Var.h()) {
                                    vu9Var.m(true, true);
                                }
                                if (vu9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        vu9Var.j();
                        lb5.m1(vu9Var.getContext(), new cu9(vu9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new mu9(this));
        frameLayout.addView(textureView, rwe.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(hl.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, rwe.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(fn2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        uu9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fn2.o(-16777216, 204), fn2.o(-16777216, 102), 0}));
        uu9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.o(-16777216, 204), fn2.o(-16777216, 102), 0}));
        uu9Var.addView(view2);
        cpa cpaVar = new cpa(launchActivity, j63Var);
        this.F = cpaVar;
        cpaVar.setOccupyStatusBar(false);
        cpaVar.setForceSkipTouches(true);
        cpaVar.setTitleColor(-1);
        cpaVar.setSubtitleColor(fn2.o(-1, 179));
        cpaVar.s0 = true;
        cpaVar.m0 = -1;
        cpaVar.updateColors();
        int o = fn2.o(-1, 42);
        cpaVar.t0 = true;
        cpaVar.o0 = o;
        cpaVar.updateColors();
        cpaVar.setBackButtonImage(2131231246);
        g15 g15Var = new g15();
        g15Var.a(-14933463);
        g15 g15Var2 = g15Var;
        if (Build.VERSION.SDK_INT >= 31) {
            su9 su9Var = new su9(new pi9(uu9Var, (byte) 11));
            this.s = su9Var;
            g15Var2 = su9Var;
        }
        ?? ll0Var = new ll0(g15Var2, g15Var2, g15Var2);
        n05Var.i(uu9Var);
        ll0Var.j = n05Var;
        ll0Var.k = true;
        er erVar = new er(this, (byte) 6);
        ol0 ol0Var = new ol0(j63Var);
        ol0Var.e = new pi9(erVar, (byte) 12);
        ol0Var.f(0, 0);
        ol0Var.e(0, 0);
        ol0Var.d(0, 0);
        cpaVar.S = ll0Var;
        cpaVar.T = ol0Var;
        cpaVar.s();
        mpa mpaVar = new mpa(launchActivity);
        this.K = mpaVar;
        mpaVar.setOnShownChanged(new bm0((byte) 25));
        cpaVar.setMenuOverlayProvider(new yf0(this, (byte) 5));
        jpa u = cpaVar.u();
        u.a(1, 2131232437).setContentDescription(xd6.M0(2131754803, null));
        boolean W = gd2.W(chat);
        kpa a = u.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(xd6.M0(2131754834, null));
        this.N = a.e(9, 2131232211, xd6.M0(2131742981, null));
        if (W) {
            i = 2131743129;
        } else {
            i = 2131743028;
        }
        this.O = a.e(10, 2131232124, xd6.M0(i, null));
        this.P = a.e(11, 2131232439, xd6.M0(2131742992, null));
        if (W) {
            i2 = 2131743125;
        } else {
            i2 = 2131743024;
        }
        a8 e = a.e(12, 2131232095, xd6.M0(i2, null));
        this.Q = e;
        int v0 = xrb.v0(xrb.q7, j63Var);
        e.d(v0, v0);
        cpaVar.setActionBarMenuOnItemClick(new ou9(this));
        uu9Var.addView(cpaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        er erVar2 = new er(this, (byte) 6);
        ol0 ol0Var2 = new ol0(j63Var);
        ol0Var2.e = new pi9(erVar2, (byte) 12);
        ol0Var2.f(0, 0);
        ol0Var2.e(0, 0);
        ol0Var2.d(0, 0);
        bh2 bh2Var = new bh2(launchActivity, 2131232443, ll0Var, ol0Var2, xd6.M0(2131743081, null));
        this.H = bh2Var;
        bh2Var.setOnClickListener(new View.OnClickListener(this) {
            public final vu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                vu9 vu9Var = this.b;
                switch (b) {
                    case 0:
                        cu9 cu9Var = vu9Var.Z;
                        if (vu9Var.g()) {
                            if (vu9Var.a0) {
                                vu9Var.a0 = false;
                                hl.r(cu9Var);
                                vu9Var.l(!vu9Var.W, true);
                                return;
                            }
                            vu9Var.a0 = true;
                            hl.e3(cu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (vu9Var.T) {
                            vu9Var.k(!vu9Var.n0, true);
                            return;
                        } else {
                            vu9Var.m(true, true);
                            return;
                        }
                    case 1:
                        vu9Var.j();
                        vu9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = vu9Var.a;
                        vu9Var.j();
                        if (vu9Var.v0) {
                            if (vu9Var.g()) {
                                vu9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hl.P1()) {
                                vu9Var.m(true, true);
                                return;
                            } else {
                                if (vu9Var.S == vu9Var.h()) {
                                    vu9Var.m(true, true);
                                }
                                if (vu9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        vu9Var.j();
                        lb5.m1(vu9Var.getContext(), new cu9(vu9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        er erVar3 = new er(this, (byte) 6);
        ol0 ol0Var3 = new ol0(j63Var);
        ol0Var3.e = new pi9(erVar3, (byte) 12);
        ol0Var3.f(0, 0);
        ol0Var3.e(0, 0);
        ol0Var3.d(0, 0);
        bh2 bh2Var2 = new bh2(launchActivity, 2131232826, ll0Var, ol0Var3, xd6.M0(2131743022, null));
        this.I = bh2Var2;
        bh2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final vu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                vu9 vu9Var = this.b;
                switch (b) {
                    case 0:
                        cu9 cu9Var = vu9Var.Z;
                        if (vu9Var.g()) {
                            if (vu9Var.a0) {
                                vu9Var.a0 = false;
                                hl.r(cu9Var);
                                vu9Var.l(!vu9Var.W, true);
                                return;
                            }
                            vu9Var.a0 = true;
                            hl.e3(cu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (vu9Var.T) {
                            vu9Var.k(!vu9Var.n0, true);
                            return;
                        } else {
                            vu9Var.m(true, true);
                            return;
                        }
                    case 1:
                        vu9Var.j();
                        vu9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = vu9Var.a;
                        vu9Var.j();
                        if (vu9Var.v0) {
                            if (vu9Var.g()) {
                                vu9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hl.P1()) {
                                vu9Var.m(true, true);
                                return;
                            } else {
                                if (vu9Var.S == vu9Var.h()) {
                                    vu9Var.m(true, true);
                                }
                                if (vu9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        vu9Var.j();
                        lb5.m1(vu9Var.getContext(), new cu9(vu9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        fu9 fu9Var = new fu9(fn2.o(fn2.k(xrb.w0(null, xrb.uh, false), -14933463), 191));
        ol0 ol0Var4 = new ol0(j63Var);
        ol0Var4.e = new pi9(fu9Var, (byte) 12);
        ol0Var4.f(0, 0);
        ol0Var4.e(0, 0);
        ol0Var4.d(0, 0);
        bh2 bh2Var3 = new bh2(launchActivity, 2131232442, ll0Var, ol0Var4, xd6.M0(2131743008, null));
        bh2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final vu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                vu9 vu9Var = this.b;
                switch (b) {
                    case 0:
                        cu9 cu9Var = vu9Var.Z;
                        if (vu9Var.g()) {
                            if (vu9Var.a0) {
                                vu9Var.a0 = false;
                                hl.r(cu9Var);
                                vu9Var.l(!vu9Var.W, true);
                                return;
                            }
                            vu9Var.a0 = true;
                            hl.e3(cu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (vu9Var.T) {
                            vu9Var.k(!vu9Var.n0, true);
                            return;
                        } else {
                            vu9Var.m(true, true);
                            return;
                        }
                    case 1:
                        vu9Var.j();
                        vu9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = vu9Var.a;
                        vu9Var.j();
                        if (vu9Var.v0) {
                            if (vu9Var.g()) {
                                vu9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hl.P1()) {
                                vu9Var.m(true, true);
                                return;
                            } else {
                                if (vu9Var.S == vu9Var.h()) {
                                    vu9Var.m(true, true);
                                }
                                if (vu9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        vu9Var.j();
                        lb5.m1(vu9Var.getContext(), new cu9(vu9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(bh2Var, rwe.o(104, 92));
        linearLayout.addView(bh2Var2, rwe.o(104, 92));
        linearLayout.addView(bh2Var3, rwe.o(104, 92));
        uu9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        uu9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        uu9Var.addView(mpaVar, new FrameLayout.LayoutParams(-1, -1));
        iu9 iu9Var = new iu9(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(uu9Var, iu9Var);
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

    public static void o(id idVar) {
        idVar.j(xrb.w0(null, xrb.lh, false));
        idVar.show();
        idVar.o(xrb.w0(null, xrb.eh, false));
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
        cpa cpaVar = this.F;
        cpaVar.setAlpha(f);
        cpaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = xrb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(xrb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = xrb.eh;
        editTextBoldCursor.setTextColor(xrb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(xrb.w0(null, xrb.fh, false));
        editTextBoldCursor.setCursorColor(xrb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, hl.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, rwe.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = lq7.v2;
        ed2 ed2Var = this.c;
        if (i == i5) {
            if (ed2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ed2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == lq7.T) {
            if (((TLRPC.ChatFull) objArr[0]).id == ed2Var.c) {
                s();
            }
        } else if (i == lq7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = gd2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743096;
                    } else {
                        i4 = 2131742963;
                    }
                    M0 = xd6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = b00.k(new StringBuilder(xd6.M0(2131751062, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743122;
                    } else {
                        i3 = 2131743014;
                    }
                    M0 = xd6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                id idVar = c.a;
                idVar.S = xd6.M0(2131742950, null);
                idVar.U = M0;
                c.j(xd6.M0(2131747550, null), null);
                c.i(new gu9(this, (byte) 1));
                try {
                    o(idVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == lq7.C2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        hl.r(this.q0);
        this.a0 = false;
        hl.r(this.Z);
        hl.r(this.M0);
        hl.r(this.N0);
        hl.r(this.O0);
        qu9 qu9Var = this.K0;
        if (qu9Var != null) {
            qu9Var.dismiss();
        }
        cu9 cu9Var = new cu9(this, (byte) 0);
        uu9 uu9Var = this.f;
        vu9 vu9Var = uu9Var.P;
        vu9Var.H0 = true;
        vu9Var.u();
        if (!vu9Var.T && uu9Var.getHeight() != 0) {
            uu9Var.a(uu9Var.getHeight() - vu9Var.e0, 250L, cu9Var);
        } else {
            uu9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(cu9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        hl.r(this.q0);
        this.a0 = false;
        hl.r(this.Z);
        hl.r(this.M0);
        hl.r(this.N0);
        hl.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        lq7.f(i).n(this, lq7.v2);
        lq7.f(i2).n(this, lq7.M0);
        lq7.f(i2).n(this, lq7.T);
        lq7.e().n(this, lq7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        cu9 cu9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(cu9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        lb5.t5 = false;
        lq7.e().k(lq7.E2, new Object[0]);
        tc5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        String p;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ef7 s1 = ef7.s1(i);
        String K = gd2.K(this.d, false);
        if (gd2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                p = null;
            } else {
                p = uv6.p(s1.N2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            ed2 ed2Var = this.c;
            exportgroupcallinvite.call = ed2Var.h(ed2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new bo7(this, p, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(uv6.p(s1.N2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ef7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new bo7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (hl.P1() || this.S == h()) {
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
                if (gd2.W(this.d)) {
                    i = 2131743124;
                } else {
                    i = 2131743016;
                }
                str2 = xd6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            qu9 qu9Var = new qu9(this, getContext(), str2, str);
            this.K0 = qu9Var;
            qu9Var.n2 = new es8(this, (byte) 11);
            qu9Var.setOnDismissListener(new gu9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        cu9 cu9Var = this.q0;
        hl.r(cu9Var);
        if (this.T && this.n0 && !this.J0) {
            hl.e3(cu9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu9.k(boolean, boolean):void");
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
                this.Y.setInterpolator(v43.f);
                this.Y.addUpdateListener(new eu9(this, (byte) 2));
                this.Y.addListener(new pu9(this, (byte) 0));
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
        hl.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        uu9 uu9Var = this.f;
        uu9Var.i();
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
        if (z2 && uu9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(v43.f);
            this.V.addUpdateListener(new eu9(this, (byte) 0));
            this.V.addListener(new pu9(this, (byte) 1));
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
        this.F.M();
        jl0 jl0Var = (jl0) this.H.c;
        jl0Var.updateColors();
        jl0Var.invalidateSelf();
        jl0 jl0Var2 = (jl0) this.I.c;
        jl0Var2.updateColors();
        jl0Var2.invalidateSelf();
        u();
        a(this.o0);
        uu9 uu9Var = this.f;
        uu9Var.requestLayout();
        uu9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        mpa mpaVar = this.K;
        if (mpaVar.I) {
            mpaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        u7f b7dVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uu9 uu9Var = this.f;
        setContentView(uu9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = g11.a;
        attributes.flags = i | (-2147278464);
        hl.g2();
        hl.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        uu9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        r7f.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        es8 es8Var = new es8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            b7dVar = new d7d(window, es8Var);
        } else if (i3 >= 30) {
            b7dVar = new d7d(window, es8Var);
        } else if (i3 >= 26) {
            b7dVar = new b7d(window, es8Var);
        } else {
            b7dVar = new b7d(window, es8Var);
        }
        b7dVar.b();
        b7dVar.d();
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
            this.y0.addUpdateListener(new eu9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        ed2 ed2Var = this.c;
        boolean z = ed2Var.w;
        a8 a8Var = this.P;
        if (z) {
            a8Var.setSubtext(hl.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ed2Var.b.record_start_date, false, false));
            hl.e3(this.O0, 1000L);
            return;
        }
        a8Var.setSubtext(null);
    }

    public final void r() {
        int i;
        int i2;
        float f;
        boolean g = g();
        if (g) {
            i = 2131232828;
        } else {
            i = 2131232826;
        }
        if (!this.v0) {
            i2 = 2131743036;
        } else if (g) {
            i2 = 2131743004;
        } else {
            i2 = 2131743022;
        }
        String M0 = xd6.M0(i2, null);
        bh2 bh2Var = this.I;
        ((ImageView) bh2Var.b).setImageResource(i);
        ((TextView) bh2Var.d).setText(M0);
        bh2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) bh2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        bh2Var.setAlpha(f);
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
        ef7 s1 = ef7.s1(this.b.a);
        ed2 ed2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ed2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(ed2Var.b.title)) {
            str = ed2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        cpa cpaVar = this.F;
        if (!TextUtils.equals(cpaVar.getTitle(), str)) {
            cpaVar.setTitle(str);
        }
        if (cpaVar.getTitleTextView() != null && (cpaVar.getTitleTextView().getRightDrawable() == null || this.w0 != ed2Var.w)) {
            this.w0 = ed2Var.w;
            cpaVar.getTitleTextView().i(null);
            cpaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        cpaVar.setSubtitle(xd6.G(ed2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = gd2.w(14, this.d);
        if (!gd2.t0(this.d) && !gd2.y(3, this.d)) {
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
        a8 a8Var = this.P;
        a8Var.setVisibility(i3);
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
        if (ed2Var.w) {
            i5 = 2131742967;
        } else {
            i5 = 2131742992;
        }
        a8Var.setText(xd6.M0(i5, null));
        if (gd2.t0(this.d) || (gd2.N(this.d) && gd2.w(3, this.d))) {
            z2 = true;
        }
        bh2 bh2Var = this.H;
        ((ImageView) bh2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        bh2Var.setAlpha(f);
        hl.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        wh8 wh8Var;
        super.show();
        k5 k5Var = this.b;
        lq7.f(k5Var.a).a(this, lq7.v2);
        lq7.f(k5Var.a).a(this, lq7.M0);
        lq7.f(k5Var.a).a(this, lq7.T);
        lq7.e().a(this, lq7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        av9 av9Var = av9.w;
        if (av9Var != null && (wh8Var = av9Var.a) != null && wh8Var.g()) {
            av9 av9Var2 = av9.w;
            if (av9Var2.a != null) {
                uh8 uh8Var = av9Var2.e;
                av9Var2.e = null;
                av9Var2.b.a = null;
                av9Var2.a.a(new wu9(av9Var2, uh8Var, (byte) 0));
                hl.d3(new zi6((byte) 22));
            }
        }
        lb5.t5 = true;
        lq7.e().k(lq7.E2, new Object[0]);
        tc5.k(this.a);
        this.f.O = true;
        v();
        s();
        hl.e3(this.M0, 15000L);
        hl.e3(this.N0, 2000L);
    }

    public final void t() {
        u7f b7dVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        es8 es8Var = new es8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            b7dVar = new d7d(window, es8Var);
        } else if (i >= 30) {
            b7dVar = new d7d(window, es8Var);
        } else if (i >= 26) {
            b7dVar = new b7d(window, es8Var);
        } else {
            b7dVar = new b7d(window, es8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        b7dVar.c(z);
        if (g() && !this.n0) {
            b7dVar.a();
        } else {
            b7dVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            uu9 uu9Var = this.f;
            if (uu9Var.isShown() && uu9Var.getAlpha() >= 1.0f && uu9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || uu9Var.g() <= 0)) {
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
