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
public final class yv9 extends Dialog implements kr7, VoIPService.StateListener {
    public static yv9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final lqa F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final uh2 H;
    public boolean H0;
    public final uh2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final uqa K;
    public tv9 K0;
    public final gz2 L;
    public final fv9 L0;
    public final sqa M;
    public final fv9 M0;
    public final a8 N;
    public final fv9 N0;
    public final a8 O;
    public final fv9 O0;
    public final a8 P;
    public final nv9 P0;
    public final a8 Q;
    public kt5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final fv9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final yd2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final d73 e;
    public int e0;
    public final xv9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public uua l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final fv9 q0;
    public final j15 r;
    public Surface r0;
    public final vv9 s;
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

    public yv9(LaunchActivity launchActivity, k5 k5Var, yd2 yd2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        d73 d73Var = new d73();
        this.e = d73Var;
        j15 j15Var = new j15();
        this.r = j15Var;
        this.L = new gz2(this);
        this.R = kt5.e;
        this.Z = new fv9(this, (byte) 6);
        this.h0 = gl.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new fv9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new fv9(this, (byte) 1);
        this.M0 = new fv9(this, (byte) 2);
        this.N0 = new fv9(this, (byte) 3);
        this.O0 = new fv9(this, (byte) 4);
        this.P0 = new nv9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = yd2Var;
        this.d = chat;
        ArrayList arrayList = yd2Var.f;
        if (!arrayList.isEmpty() && ((zd2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((zd2) arrayList.get(0)).c;
        }
        xv9 xv9Var = new xv9(this, launchActivity);
        this.f = xv9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new ov9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final yv9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                yv9 yv9Var = this.b;
                switch (b) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (yv9Var.g()) {
                            if (yv9Var.a0) {
                                yv9Var.a0 = false;
                                gl.r(fv9Var);
                                yv9Var.l(!yv9Var.W, true);
                                return;
                            }
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (yv9Var.T) {
                            yv9Var.k(!yv9Var.n0, true);
                            return;
                        } else {
                            yv9Var.m(true, true);
                            return;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (yv9Var.g()) {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                yv9Var.m(true, true);
                                return;
                            } else {
                                if (yv9Var.S == yv9Var.h()) {
                                    yv9Var.m(true, true);
                                }
                                if (yv9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new pv9(this));
        frameLayout.addView(textureView, vxe.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(gl.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, vxe.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(yn2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, vxe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        xv9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yn2.o(-16777216, 204), yn2.o(-16777216, 102), 0}));
        xv9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.o(-16777216, 204), yn2.o(-16777216, 102), 0}));
        xv9Var.addView(view2);
        lqa lqaVar = new lqa(launchActivity, d73Var);
        this.F = lqaVar;
        lqaVar.setOccupyStatusBar(false);
        lqaVar.setForceSkipTouches(true);
        lqaVar.setTitleColor(-1);
        lqaVar.setSubtitleColor(yn2.o(-1, 179));
        lqaVar.d0(-1, false);
        lqaVar.c0(yn2.o(-1, 42), false);
        lqaVar.setBackButtonImage(2131231246);
        d25 d25Var = new d25();
        d25Var.a(-14933463);
        d25 d25Var2 = d25Var;
        if (Build.VERSION.SDK_INT >= 31) {
            vv9 vv9Var = new vv9(new tj9(xv9Var, (byte) 11));
            this.s = vv9Var;
            d25Var2 = vv9Var;
        }
        ?? wl0Var = new wl0(d25Var2, d25Var2, d25Var2);
        j15Var.i(xv9Var);
        wl0Var.j = j15Var;
        wl0Var.k = true;
        dr drVar = new dr(this, (byte) 6);
        zl0 zl0Var = new zl0(d73Var);
        zl0Var.e = new tj9(drVar, (byte) 12);
        zl0Var.f(0, 0);
        zl0Var.e(0, 0);
        zl0Var.d(0, 0);
        lqaVar.a0 = wl0Var;
        lqaVar.b0 = zl0Var;
        lqaVar.B();
        uqa uqaVar = new uqa(launchActivity);
        this.K = uqaVar;
        uqaVar.setOnShownChanged(new mm0((byte) 25));
        lqaVar.setMenuOverlayProvider(new ig0(this, (byte) 6));
        rqa F = lqaVar.F();
        F.a(1, 2131232437).setContentDescription(ue6.M0(2131754803, null));
        boolean W = ae2.W(chat);
        sqa a = F.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(ue6.M0(2131754834, null));
        this.N = a.e(9, 2131232211, ue6.M0(2131742976, null));
        if (W) {
            i = 2131743124;
        } else {
            i = 2131743023;
        }
        this.O = a.e(10, 2131232124, ue6.M0(i, null));
        this.P = a.e(11, 2131232439, ue6.M0(2131742987, null));
        if (W) {
            i2 = 2131743120;
        } else {
            i2 = 2131743019;
        }
        a8 e = a.e(12, 2131232095, ue6.M0(i2, null));
        this.Q = e;
        int v0 = etb.v0(etb.q7, d73Var);
        e.d(v0, v0);
        lqaVar.setActionBarMenuOnItemClick(new rv9(this));
        xv9Var.addView(lqaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        dr drVar2 = new dr(this, (byte) 6);
        zl0 zl0Var2 = new zl0(d73Var);
        zl0Var2.e = new tj9(drVar2, (byte) 12);
        zl0Var2.f(0, 0);
        zl0Var2.e(0, 0);
        zl0Var2.d(0, 0);
        uh2 uh2Var = new uh2(launchActivity, 2131232443, wl0Var, zl0Var2, ue6.M0(2131743076, null));
        this.H = uh2Var;
        uh2Var.setOnClickListener(new View.OnClickListener(this) {
            public final yv9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                yv9 yv9Var = this.b;
                switch (b) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (yv9Var.g()) {
                            if (yv9Var.a0) {
                                yv9Var.a0 = false;
                                gl.r(fv9Var);
                                yv9Var.l(!yv9Var.W, true);
                                return;
                            }
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (yv9Var.T) {
                            yv9Var.k(!yv9Var.n0, true);
                            return;
                        } else {
                            yv9Var.m(true, true);
                            return;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (yv9Var.g()) {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                yv9Var.m(true, true);
                                return;
                            } else {
                                if (yv9Var.S == yv9Var.h()) {
                                    yv9Var.m(true, true);
                                }
                                if (yv9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        dr drVar3 = new dr(this, (byte) 6);
        zl0 zl0Var3 = new zl0(d73Var);
        zl0Var3.e = new tj9(drVar3, (byte) 12);
        zl0Var3.f(0, 0);
        zl0Var3.e(0, 0);
        zl0Var3.d(0, 0);
        uh2 uh2Var2 = new uh2(launchActivity, 2131232827, wl0Var, zl0Var3, ue6.M0(2131743017, null));
        this.I = uh2Var2;
        uh2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final yv9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                yv9 yv9Var = this.b;
                switch (b) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (yv9Var.g()) {
                            if (yv9Var.a0) {
                                yv9Var.a0 = false;
                                gl.r(fv9Var);
                                yv9Var.l(!yv9Var.W, true);
                                return;
                            }
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (yv9Var.T) {
                            yv9Var.k(!yv9Var.n0, true);
                            return;
                        } else {
                            yv9Var.m(true, true);
                            return;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (yv9Var.g()) {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                yv9Var.m(true, true);
                                return;
                            } else {
                                if (yv9Var.S == yv9Var.h()) {
                                    yv9Var.m(true, true);
                                }
                                if (yv9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        iv9 iv9Var = new iv9(yn2.o(yn2.k(etb.w0(null, etb.uh, false), -14933463), 191));
        zl0 zl0Var4 = new zl0(d73Var);
        zl0Var4.e = new tj9(iv9Var, (byte) 12);
        zl0Var4.f(0, 0);
        zl0Var4.e(0, 0);
        zl0Var4.d(0, 0);
        uh2 uh2Var3 = new uh2(launchActivity, 2131232442, wl0Var, zl0Var4, ue6.M0(2131743003, null));
        uh2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final yv9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                yv9 yv9Var = this.b;
                switch (b) {
                    case 0:
                        fv9 fv9Var = yv9Var.Z;
                        if (yv9Var.g()) {
                            if (yv9Var.a0) {
                                yv9Var.a0 = false;
                                gl.r(fv9Var);
                                yv9Var.l(!yv9Var.W, true);
                                return;
                            }
                            yv9Var.a0 = true;
                            gl.e3(fv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (yv9Var.T) {
                            yv9Var.k(!yv9Var.n0, true);
                            return;
                        } else {
                            yv9Var.m(true, true);
                            return;
                        }
                    case 1:
                        yv9Var.j();
                        yv9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = yv9Var.a;
                        yv9Var.j();
                        if (yv9Var.v0) {
                            if (yv9Var.g()) {
                                yv9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                yv9Var.m(true, true);
                                return;
                            } else {
                                if (yv9Var.S == yv9Var.h()) {
                                    yv9Var.m(true, true);
                                }
                                if (yv9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        yv9Var.j();
                        jc5.g1(yv9Var.getContext(), new fv9(yv9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(uh2Var, vxe.o(104, 92));
        linearLayout.addView(uh2Var2, vxe.o(104, 92));
        linearLayout.addView(uh2Var3, vxe.o(104, 92));
        xv9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        xv9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        xv9Var.addView(uqaVar, new FrameLayout.LayoutParams(-1, -1));
        lv9 lv9Var = new lv9(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(xv9Var, lv9Var);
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

    public static void o(hd hdVar) {
        hdVar.j(etb.w0(null, etb.lh, false));
        hdVar.show();
        hdVar.o(etb.w0(null, etb.eh, false));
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
        lqa lqaVar = this.F;
        lqaVar.setAlpha(f);
        lqaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = etb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(etb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = etb.eh;
        editTextBoldCursor.setTextColor(etb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(etb.w0(null, etb.fh, false));
        editTextBoldCursor.setCursorColor(etb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, vxe.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = or7.v2;
        yd2 yd2Var = this.c;
        if (i == i5) {
            if (yd2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (yd2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == or7.T) {
            if (((TLRPC.ChatFull) objArr[0]).id == yd2Var.c) {
                s();
            }
        } else if (i == or7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = ae2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743091;
                    } else {
                        i4 = 2131742958;
                    }
                    M0 = ue6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = m00.k(new StringBuilder(ue6.M0(2131751062, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743117;
                    } else {
                        i3 = 2131743009;
                    }
                    M0 = ue6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                hd hdVar = c.a;
                hdVar.S = ue6.M0(2131742945, null);
                hdVar.U = M0;
                c.j(ue6.M0(2131747545, null), null);
                c.i(new jv9(this, (byte) 1));
                try {
                    o(hdVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == or7.C2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        gl.r(this.q0);
        this.a0 = false;
        gl.r(this.Z);
        gl.r(this.M0);
        gl.r(this.N0);
        gl.r(this.O0);
        tv9 tv9Var = this.K0;
        if (tv9Var != null) {
            tv9Var.dismiss();
        }
        fv9 fv9Var = new fv9(this, (byte) 0);
        xv9 xv9Var = this.f;
        yv9 yv9Var = xv9Var.P;
        yv9Var.H0 = true;
        yv9Var.u();
        if (!yv9Var.T && xv9Var.getHeight() != 0) {
            xv9Var.a(xv9Var.getHeight() - yv9Var.e0, 250L, fv9Var);
        } else {
            xv9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(fv9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        gl.r(this.q0);
        this.a0 = false;
        gl.r(this.Z);
        gl.r(this.M0);
        gl.r(this.N0);
        gl.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        or7.f(i).n(this, or7.v2);
        or7.f(i2).n(this, or7.M0);
        or7.f(i2).n(this, or7.T);
        or7.e().n(this, or7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        fv9 fv9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(fv9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        jc5.p5 = false;
        or7.e().k(or7.E2, new Object[0]);
        rd5.k(launchActivity);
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
        fg7 s1 = fg7.s1(i);
        String K = ae2.K(this.d, false);
        if (ae2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                p = null;
            } else {
                p = rw6.p(s1.N2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            yd2 yd2Var = this.c;
            exportgroupcallinvite.call = yd2Var.h(yd2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new bp7(this, p, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(rw6.p(s1.N2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = fg7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new bp7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (gl.P1() || this.S == h()) {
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
                if (ae2.W(this.d)) {
                    i = 2131743119;
                } else {
                    i = 2131743011;
                }
                str2 = ue6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            tv9 tv9Var = new tv9(this, getContext(), str2, str);
            this.K0 = tv9Var;
            tv9Var.j2 = new jc9(this, (byte) 6);
            tv9Var.setOnDismissListener(new jv9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        fv9 fv9Var = this.q0;
        gl.r(fv9Var);
        if (this.T && this.n0 && !this.J0) {
            gl.e3(fv9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv9.k(boolean, boolean):void");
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
                this.Y.setInterpolator(q53.f);
                this.Y.addUpdateListener(new hv9(this, (byte) 2));
                this.Y.addListener(new sv9(this, (byte) 0));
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
        gl.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        xv9 xv9Var = this.f;
        xv9Var.i();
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
        if (z2 && xv9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(q53.f);
            this.V.addUpdateListener(new hv9(this, (byte) 0));
            this.V.addListener(new sv9(this, (byte) 1));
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
        this.F.h0();
        ul0 ul0Var = (ul0) this.H.c;
        ul0Var.updateColors();
        ul0Var.invalidateSelf();
        ul0 ul0Var2 = (ul0) this.I.c;
        ul0Var2.updateColors();
        ul0Var2.invalidateSelf();
        u();
        a(this.o0);
        xv9 xv9Var = this.f;
        xv9Var.requestLayout();
        xv9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        uqa uqaVar = this.K;
        if (uqaVar.I) {
            uqaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        z8f g8dVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        xv9 xv9Var = this.f;
        setContentView(xv9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = r11.a;
        attributes.flags = i | (-2147278464);
        gl.g2();
        gl.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        xv9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        w8f.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        jc9 jc9Var = new jc9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            g8dVar = new i8d(window, jc9Var);
        } else if (i3 >= 30) {
            g8dVar = new i8d(window, jc9Var);
        } else if (i3 >= 26) {
            g8dVar = new g8d(window, jc9Var);
        } else {
            g8dVar = new g8d(window, jc9Var);
        }
        g8dVar.b();
        g8dVar.d();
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
            this.y0.addUpdateListener(new hv9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        yd2 yd2Var = this.c;
        boolean z = yd2Var.w;
        a8 a8Var = this.P;
        if (z) {
            a8Var.setSubtext(gl.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - yd2Var.b.record_start_date, false, false));
            gl.e3(this.O0, 1000L);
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
            i = 2131232829;
        } else {
            i = 2131232827;
        }
        if (!this.v0) {
            i2 = 2131743031;
        } else if (g) {
            i2 = 2131742999;
        } else {
            i2 = 2131743017;
        }
        String M0 = ue6.M0(i2, null);
        uh2 uh2Var = this.I;
        ((ImageView) uh2Var.b).setImageResource(i);
        ((TextView) uh2Var.d).setText(M0);
        uh2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) uh2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        uh2Var.setAlpha(f);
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
        fg7 s1 = fg7.s1(this.b.a);
        yd2 yd2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(yd2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(yd2Var.b.title)) {
            str = yd2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        lqa lqaVar = this.F;
        if (!TextUtils.equals(lqaVar.getTitle(), str)) {
            lqaVar.setTitle(str);
        }
        if (lqaVar.getTitleTextView() != null && (lqaVar.getTitleTextView().getRightDrawable() == null || this.w0 != yd2Var.w)) {
            this.w0 = yd2Var.w;
            lqaVar.getTitleTextView().i(null);
            lqaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        lqaVar.setSubtitle(ue6.G(yd2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = ae2.w(14, this.d);
        if (!ae2.t0(this.d) && !ae2.y(3, this.d)) {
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
        if (yd2Var.w) {
            i5 = 2131742962;
        } else {
            i5 = 2131742987;
        }
        a8Var.setText(ue6.M0(i5, null));
        if (ae2.t0(this.d) || (ae2.N(this.d) && ae2.w(3, this.d))) {
            z2 = true;
        }
        uh2 uh2Var = this.H;
        ((ImageView) uh2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        uh2Var.setAlpha(f);
        gl.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        cj8 cj8Var;
        super.show();
        k5 k5Var = this.b;
        or7.f(k5Var.a).a(this, or7.v2);
        or7.f(k5Var.a).a(this, or7.M0);
        or7.f(k5Var.a).a(this, or7.T);
        or7.e().a(this, or7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        dw9 dw9Var = dw9.w;
        if (dw9Var != null && (cj8Var = dw9Var.a) != null && cj8Var.g()) {
            dw9 dw9Var2 = dw9.w;
            if (dw9Var2.a != null) {
                zi8 zi8Var = dw9Var2.e;
                dw9Var2.e = null;
                dw9Var2.b.a = null;
                dw9Var2.a.a(new zv9(dw9Var2, zi8Var, (byte) 0));
                gl.d3(new wj6((byte) 22));
            }
        }
        jc5.p5 = true;
        or7.e().k(or7.E2, new Object[0]);
        rd5.k(this.a);
        this.f.O = true;
        v();
        s();
        gl.e3(this.M0, 15000L);
        gl.e3(this.N0, 2000L);
    }

    public final void t() {
        z8f g8dVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        jc9 jc9Var = new jc9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            g8dVar = new i8d(window, jc9Var);
        } else if (i >= 30) {
            g8dVar = new i8d(window, jc9Var);
        } else if (i >= 26) {
            g8dVar = new g8d(window, jc9Var);
        } else {
            g8dVar = new g8d(window, jc9Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        g8dVar.c(z);
        if (g() && !this.n0) {
            g8dVar.a();
        } else {
            g8dVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            xv9 xv9Var = this.f;
            if (xv9Var.isShown() && xv9Var.getAlpha() >= 1.0f && xv9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || xv9Var.g() <= 0)) {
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
