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
public final class wt9 extends Dialog implements kp7, VoIPService.StateListener {
    public static wt9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final eoa F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final zh2 H;
    public boolean H0;
    public final zh2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final ooa K;
    public rt9 K0;
    public final iz2 L;
    public final dt9 L0;
    public final moa M;
    public final dt9 M0;
    public final a8 N;
    public final dt9 N0;
    public final a8 O;
    public final dt9 O0;
    public final a8 P;
    public final lt9 P0;
    public final a8 Q;
    public gs5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final dt9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final be2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final f73 e;
    public int e0;
    public final vt9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public qsa l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final dt9 q0;
    public final o05 r;
    public Surface r0;
    public final tt9 s;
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

    public wt9(LaunchActivity launchActivity, k5 k5Var, be2 be2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        f73 f73Var = new f73();
        this.e = f73Var;
        o05 o05Var = new o05();
        this.r = o05Var;
        this.L = new iz2(this);
        this.R = gs5.e;
        this.Z = new dt9(this, (byte) 6);
        this.h0 = hm.L(5.0f);
        boolean z = true;
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new dt9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new dt9(this, (byte) 1);
        this.M0 = new dt9(this, (byte) 2);
        this.N0 = new dt9(this, (byte) 3);
        this.O0 = new dt9(this, (byte) 4);
        this.P0 = new lt9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = be2Var;
        this.d = chat;
        ArrayList arrayList = be2Var.f;
        if (!arrayList.isEmpty() && ((ce2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((ce2) arrayList.get(0)).c;
        }
        vt9 vt9Var = new vt9(this, launchActivity);
        this.f = vt9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new mt9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final wt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                wt9 wt9Var = this.b;
                switch (b) {
                    case 0:
                        dt9 dt9Var = wt9Var.Z;
                        if (wt9Var.g()) {
                            if (wt9Var.a0) {
                                wt9Var.a0 = false;
                                hm.r(dt9Var);
                                wt9Var.l(!wt9Var.W, true);
                                return;
                            }
                            wt9Var.a0 = true;
                            hm.d3(dt9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wt9Var.T) {
                            wt9Var.k(!wt9Var.n0, true);
                            return;
                        } else {
                            wt9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wt9Var.j();
                        wt9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wt9Var.a;
                        wt9Var.j();
                        if (wt9Var.v0) {
                            if (wt9Var.g()) {
                                wt9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hm.O1()) {
                                wt9Var.m(true, true);
                                return;
                            } else {
                                if (wt9Var.S == wt9Var.h()) {
                                    wt9Var.m(true, true);
                                }
                                if (wt9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wt9Var.j();
                        db5.m1(wt9Var.getContext(), new dt9(wt9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new nt9(this));
        frameLayout.addView(textureView, dve.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(hm.L(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, dve.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(co2.p(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, dve.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        vt9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{co2.p(-16777216, 204), co2.p(-16777216, 102), 0}));
        vt9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.p(-16777216, 204), co2.p(-16777216, 102), 0}));
        vt9Var.addView(view2);
        eoa eoaVar = new eoa(launchActivity, f73Var);
        this.F = eoaVar;
        eoaVar.setOccupyStatusBar(false);
        eoaVar.setForceSkipTouches(true);
        eoaVar.setTitleColor(-1);
        eoaVar.setSubtitleColor(co2.p(-1, 179));
        eoaVar.s0 = true;
        eoaVar.m0 = -1;
        eoaVar.updateColors();
        int p = co2.p(-1, 42);
        eoaVar.t0 = true;
        eoaVar.o0 = p;
        eoaVar.updateColors();
        eoaVar.setBackButtonImage(2131231244);
        h15 h15Var = new h15();
        h15Var.a(-14933463);
        h15 h15Var2 = h15Var;
        if (Build.VERSION.SDK_INT >= 31) {
            tt9 tt9Var = new tt9(new y89(vt9Var, (byte) 14));
            this.s = tt9Var;
            h15Var2 = tt9Var;
        }
        ?? lm0Var = new lm0(h15Var2, h15Var2, h15Var2);
        o05Var.i(vt9Var);
        lm0Var.j = o05Var;
        lm0Var.k = true;
        es esVar = new es(this, (byte) 6);
        om0 om0Var = new om0(f73Var);
        om0Var.e = new y89(esVar, (byte) 15);
        om0Var.f(0, 0);
        om0Var.e(0, 0);
        om0Var.d(0, 0);
        eoaVar.S = lm0Var;
        eoaVar.T = om0Var;
        eoaVar.t();
        ooa ooaVar = new ooa(launchActivity);
        this.K = ooaVar;
        ooaVar.setOnShownChanged(new bn0((byte) 25));
        eoaVar.setMenuOverlayProvider(new yg0(this, (byte) 5));
        loa v = eoaVar.v();
        v.a(1, 2131232435).setContentDescription(nd6.M0(2131754803, null));
        boolean W = de2.W(chat);
        moa a = v.a(2, 2131231248);
        this.M = a;
        a.setContentDescription(nd6.M0(2131754834, null));
        this.N = a.e(9, 2131232209, nd6.M0(2131742957, null));
        if (W) {
            i = 2131743105;
        } else {
            i = 2131743004;
        }
        this.O = a.e(10, 2131232122, nd6.M0(i, null));
        this.P = a.e(11, 2131232437, nd6.M0(2131742968, null));
        if (W) {
            i2 = 2131743101;
        } else {
            i2 = 2131743000;
        }
        a8 e = a.e(12, 2131232093, nd6.M0(i2, null));
        this.Q = e;
        int v0 = brb.v0(brb.q7, f73Var);
        e.d(v0, v0);
        eoaVar.setActionBarMenuOnItemClick(new pt9(this));
        vt9Var.addView(eoaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        es esVar2 = new es(this, (byte) 6);
        om0 om0Var2 = new om0(f73Var);
        om0Var2.e = new y89(esVar2, (byte) 15);
        om0Var2.f(0, 0);
        om0Var2.e(0, 0);
        om0Var2.d(0, 0);
        zh2 zh2Var = new zh2(launchActivity, 2131232441, lm0Var, om0Var2, nd6.M0(2131743057, null));
        this.H = zh2Var;
        zh2Var.setOnClickListener(new View.OnClickListener(this) {
            public final wt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                wt9 wt9Var = this.b;
                switch (b) {
                    case 0:
                        dt9 dt9Var = wt9Var.Z;
                        if (wt9Var.g()) {
                            if (wt9Var.a0) {
                                wt9Var.a0 = false;
                                hm.r(dt9Var);
                                wt9Var.l(!wt9Var.W, true);
                                return;
                            }
                            wt9Var.a0 = true;
                            hm.d3(dt9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wt9Var.T) {
                            wt9Var.k(!wt9Var.n0, true);
                            return;
                        } else {
                            wt9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wt9Var.j();
                        wt9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wt9Var.a;
                        wt9Var.j();
                        if (wt9Var.v0) {
                            if (wt9Var.g()) {
                                wt9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hm.O1()) {
                                wt9Var.m(true, true);
                                return;
                            } else {
                                if (wt9Var.S == wt9Var.h()) {
                                    wt9Var.m(true, true);
                                }
                                if (wt9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wt9Var.j();
                        db5.m1(wt9Var.getContext(), new dt9(wt9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        es esVar3 = new es(this, (byte) 6);
        om0 om0Var3 = new om0(f73Var);
        om0Var3.e = new y89(esVar3, (byte) 15);
        om0Var3.f(0, 0);
        om0Var3.e(0, 0);
        om0Var3.d(0, 0);
        zh2 zh2Var2 = new zh2(launchActivity, 2131232824, lm0Var, om0Var3, nd6.M0(2131742998, null));
        this.I = zh2Var2;
        zh2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final wt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                wt9 wt9Var = this.b;
                switch (b) {
                    case 0:
                        dt9 dt9Var = wt9Var.Z;
                        if (wt9Var.g()) {
                            if (wt9Var.a0) {
                                wt9Var.a0 = false;
                                hm.r(dt9Var);
                                wt9Var.l(!wt9Var.W, true);
                                return;
                            }
                            wt9Var.a0 = true;
                            hm.d3(dt9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wt9Var.T) {
                            wt9Var.k(!wt9Var.n0, true);
                            return;
                        } else {
                            wt9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wt9Var.j();
                        wt9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wt9Var.a;
                        wt9Var.j();
                        if (wt9Var.v0) {
                            if (wt9Var.g()) {
                                wt9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hm.O1()) {
                                wt9Var.m(true, true);
                                return;
                            } else {
                                if (wt9Var.S == wt9Var.h()) {
                                    wt9Var.m(true, true);
                                }
                                if (wt9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wt9Var.j();
                        db5.m1(wt9Var.getContext(), new dt9(wt9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        gt9 gt9Var = new gt9(co2.p(co2.l(brb.w0(null, brb.uh, false), -14933463), 191));
        om0 om0Var4 = new om0(f73Var);
        om0Var4.e = new y89(gt9Var, (byte) 15);
        om0Var4.f(0, 0);
        om0Var4.e(0, 0);
        om0Var4.d(0, 0);
        zh2 zh2Var3 = new zh2(launchActivity, 2131232440, lm0Var, om0Var4, nd6.M0(2131742984, null));
        zh2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final wt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                wt9 wt9Var = this.b;
                switch (b) {
                    case 0:
                        dt9 dt9Var = wt9Var.Z;
                        if (wt9Var.g()) {
                            if (wt9Var.a0) {
                                wt9Var.a0 = false;
                                hm.r(dt9Var);
                                wt9Var.l(!wt9Var.W, true);
                                return;
                            }
                            wt9Var.a0 = true;
                            hm.d3(dt9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wt9Var.T) {
                            wt9Var.k(!wt9Var.n0, true);
                            return;
                        } else {
                            wt9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wt9Var.j();
                        wt9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wt9Var.a;
                        wt9Var.j();
                        if (wt9Var.v0) {
                            if (wt9Var.g()) {
                                wt9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (hm.O1()) {
                                wt9Var.m(true, true);
                                return;
                            } else {
                                if (wt9Var.S == wt9Var.h()) {
                                    wt9Var.m(true, true);
                                }
                                if (wt9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wt9Var.j();
                        db5.m1(wt9Var.getContext(), new dt9(wt9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(zh2Var, dve.o(104, 92));
        linearLayout.addView(zh2Var2, dve.o(104, 92));
        linearLayout.addView(zh2Var3, dve.o(104, 92));
        vt9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        vt9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        vt9Var.addView(ooaVar, new FrameLayout.LayoutParams(-1, -1));
        jt9 jt9Var = new jt9(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(vt9Var, jt9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        z = (sharedInstance == null || sharedInstance.getCallState() != 3) ? false : z;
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

    public static void o(ie ieVar) {
        ieVar.j(brb.w0(null, brb.lh, false));
        ieVar.show();
        ieVar.o(brb.w0(null, brb.eh, false));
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
        eoa eoaVar = this.F;
        eoaVar.setAlpha(f);
        eoaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = brb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(brb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = brb.eh;
        editTextBoldCursor.setTextColor(brb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(brb.w0(null, brb.fh, false));
        editTextBoldCursor.setCursorColor(brb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, dve.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = op7.v2;
        be2 be2Var = this.c;
        if (i == i5) {
            if (be2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (be2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == op7.T) {
            if (((TLRPC.ChatFull) objArr[0]).id == be2Var.c) {
                s();
            }
        } else if (i == op7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = de2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743072;
                    } else {
                        i4 = 2131742939;
                    }
                    M0 = nd6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = b10.k(new StringBuilder(nd6.M0(2131751038, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743098;
                    } else {
                        i3 = 2131742990;
                    }
                    M0 = nd6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                ie ieVar = c.a;
                ieVar.S = nd6.M0(2131742926, null);
                ieVar.U = M0;
                c.j(nd6.M0(2131747526, null), null);
                c.i(new ht9(this, (byte) 1));
                try {
                    o(ieVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == op7.C2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        hm.r(this.q0);
        this.a0 = false;
        hm.r(this.Z);
        hm.r(this.M0);
        hm.r(this.N0);
        hm.r(this.O0);
        rt9 rt9Var = this.K0;
        if (rt9Var != null) {
            rt9Var.dismiss();
        }
        dt9 dt9Var = new dt9(this, (byte) 0);
        vt9 vt9Var = this.f;
        wt9 wt9Var = vt9Var.P;
        wt9Var.H0 = true;
        wt9Var.u();
        if (!wt9Var.T && vt9Var.getHeight() != 0) {
            vt9Var.a(vt9Var.getHeight() - wt9Var.e0, 250L, dt9Var);
        } else {
            vt9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(dt9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        hm.r(this.q0);
        this.a0 = false;
        hm.r(this.Z);
        hm.r(this.M0);
        hm.r(this.N0);
        hm.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        op7.f(i).n(this, op7.v2);
        op7.f(i2).n(this, op7.M0);
        op7.f(i2).n(this, op7.T);
        op7.e().n(this, op7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        dt9 dt9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(dt9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        db5.t5 = false;
        op7.e().k(op7.E2, new Object[0]);
        mc5.k(launchActivity);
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
        ye7 t1 = ye7.t1(i);
        String K = de2.K(this.d, false);
        if (de2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = ow6.o(t1.N2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            be2 be2Var = this.c;
            exportgroupcallinvite.call = be2Var.h(be2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new un7(this, o, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(ow6.o(t1.N2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull O0 = t1.O0(this.d.id);
            if (O0 != null && (tL_chatInviteExported = O0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(O0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ye7.m1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new un7(this, O0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (hm.O1() || this.S == h()) {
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
                if (de2.W(this.d)) {
                    i = 2131743100;
                } else {
                    i = 2131742992;
                }
                str2 = nd6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            rt9 rt9Var = new rt9(this, getContext(), str2, str);
            this.K0 = rt9Var;
            rt9Var.n2 = new dr8(this, (byte) 11);
            rt9Var.setOnDismissListener(new ht9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        dt9 dt9Var = this.q0;
        hm.r(dt9Var);
        if (this.T && this.n0 && !this.J0) {
            hm.d3(dt9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wt9.k(boolean, boolean):void");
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
                this.Y.setInterpolator(r53.f);
                this.Y.addUpdateListener(new ft9(this, (byte) 2));
                this.Y.addListener(new qt9(this, (byte) 0));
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
        hm.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        vt9 vt9Var = this.f;
        vt9Var.i();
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
        if (z2 && vt9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(r53.f);
            this.V.addUpdateListener(new ft9(this, (byte) 0));
            this.V.addListener(new qt9(this, (byte) 1));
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
        this.F.N();
        jm0 jm0Var = (jm0) this.H.c;
        jm0Var.updateColors();
        jm0Var.invalidateSelf();
        jm0 jm0Var2 = (jm0) this.I.c;
        jm0Var2.updateColors();
        jm0Var2.invalidateSelf();
        u();
        a(this.o0);
        vt9 vt9Var = this.f;
        vt9Var.requestLayout();
        vt9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        ooa ooaVar = this.K;
        if (ooaVar.I) {
            ooaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        n6f u5dVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        vt9 vt9Var = this.f;
        setContentView(vt9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = f21.a;
        attributes.flags = i | (-2147278464);
        hm.f2();
        hm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        vt9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        k6f.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        dr8 dr8Var = new dr8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            u5dVar = new w5d(window, dr8Var);
        } else if (i3 >= 30) {
            u5dVar = new w5d(window, dr8Var);
        } else if (i3 >= 26) {
            u5dVar = new u5d(window, dr8Var);
        } else {
            u5dVar = new u5d(window, dr8Var);
        }
        u5dVar.b();
        u5dVar.d();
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
            this.y0.addUpdateListener(new ft9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        be2 be2Var = this.c;
        boolean z = be2Var.w;
        a8 a8Var = this.P;
        if (z) {
            a8Var.setSubtext(hm.g0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - be2Var.b.record_start_date, false, false));
            hm.d3(this.O0, 1000L);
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
            i = 2131232826;
        } else {
            i = 2131232824;
        }
        if (!this.v0) {
            i2 = 2131743012;
        } else if (g) {
            i2 = 2131742980;
        } else {
            i2 = 2131742998;
        }
        String M0 = nd6.M0(i2, null);
        zh2 zh2Var = this.I;
        ((ImageView) zh2Var.b).setImageResource(i);
        ((TextView) zh2Var.d).setText(M0);
        zh2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) zh2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        zh2Var.setAlpha(f);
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
        ye7 t1 = ye7.t1(this.b.a);
        be2 be2Var = this.c;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(be2Var.c));
        if (N0 != null) {
            this.d = N0;
        }
        if (!TextUtils.isEmpty(be2Var.b.title)) {
            str = be2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        eoa eoaVar = this.F;
        if (!TextUtils.equals(eoaVar.getTitle(), str)) {
            eoaVar.setTitle(str);
        }
        if (eoaVar.getTitleTextView() != null && (eoaVar.getTitleTextView().getRightDrawable() == null || this.w0 != be2Var.w)) {
            this.w0 = be2Var.w;
            eoaVar.getTitleTextView().i(null);
            eoaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        eoaVar.setSubtitle(nd6.G(be2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = de2.w(14, this.d);
        if (!de2.t0(this.d) && !de2.y(3, this.d)) {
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
        if (be2Var.w) {
            i5 = 2131742943;
        } else {
            i5 = 2131742968;
        }
        a8Var.setText(nd6.M0(i5, null));
        if (de2.t0(this.d) || (de2.N(this.d) && de2.w(3, this.d))) {
            z2 = true;
        }
        zh2 zh2Var = this.H;
        ((ImageView) zh2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        zh2Var.setAlpha(f);
        hm.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        xg8 xg8Var;
        super.show();
        k5 k5Var = this.b;
        op7.f(k5Var.a).a(this, op7.v2);
        op7.f(k5Var.a).a(this, op7.M0);
        op7.f(k5Var.a).a(this, op7.T);
        op7.e().a(this, op7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        bu9 bu9Var = bu9.w;
        if (bu9Var != null && (xg8Var = bu9Var.a) != null && xg8Var.g()) {
            bu9 bu9Var2 = bu9.w;
            if (bu9Var2.a != null) {
                vg8 vg8Var = bu9Var2.e;
                bu9Var2.e = null;
                bu9Var2.b.a = null;
                bu9Var2.a.a(new xt9(bu9Var2, vg8Var, (byte) 0));
                hm.c3(new qi6((byte) 22));
            }
        }
        db5.t5 = true;
        op7.e().k(op7.E2, new Object[0]);
        mc5.k(this.a);
        this.f.O = true;
        v();
        s();
        hm.d3(this.M0, 15000L);
        hm.d3(this.N0, 2000L);
    }

    public final void t() {
        n6f u5dVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        dr8 dr8Var = new dr8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            u5dVar = new w5d(window, dr8Var);
        } else if (i >= 30) {
            u5dVar = new w5d(window, dr8Var);
        } else if (i >= 26) {
            u5dVar = new u5d(window, dr8Var);
        } else {
            u5dVar = new u5d(window, dr8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        u5dVar.c(z);
        if (g() && !this.n0) {
            u5dVar.a();
        } else {
            u5dVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            vt9 vt9Var = this.f;
            if (vt9Var.isShown() && vt9Var.getAlpha() >= 1.0f && vt9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || vt9Var.g() <= 0)) {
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
