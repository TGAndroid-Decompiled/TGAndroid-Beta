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
public final class wx9 extends Dialog implements nt7, VoIPService.StateListener {
    public static wx9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final nsa F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final hi2 H;
    public boolean H0;
    public final hi2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final wsa K;
    public rx9 K0;
    public final zz2 L;
    public final dx9 L0;
    public final usa M;
    public final dx9 M0;
    public final b8 N;
    public final dx9 N0;
    public final b8 O;
    public final dx9 O0;
    public final b8 P;
    public final lx9 P0;
    public final b8 Q;
    public nu5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final dx9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final le2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final w73 e;
    public int e0;
    public final vx9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public axa l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final dx9 q0;
    public final n25 r;
    public Surface r0;
    public final tx9 s;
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

    public wx9(LaunchActivity launchActivity, k5 k5Var, le2 le2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        w73 w73Var = new w73();
        this.e = w73Var;
        n25 n25Var = new n25();
        this.r = n25Var;
        this.L = new zz2(this);
        this.R = nu5.e;
        this.Z = new dx9(this, (byte) 6);
        this.h0 = pl.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new dx9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new dx9(this, (byte) 1);
        this.M0 = new dx9(this, (byte) 2);
        this.N0 = new dx9(this, (byte) 3);
        this.O0 = new dx9(this, (byte) 4);
        this.P0 = new lx9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = le2Var;
        this.d = chat;
        ArrayList arrayList = le2Var.f;
        if (!arrayList.isEmpty() && ((me2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((me2) arrayList.get(0)).c;
        }
        vx9 vx9Var = new vx9(this, launchActivity);
        this.f = vx9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new mx9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final wx9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                wx9 wx9Var = this.b;
                switch (b) {
                    case 0:
                        dx9 dx9Var = wx9Var.Z;
                        if (wx9Var.g()) {
                            if (wx9Var.a0) {
                                wx9Var.a0 = false;
                                pl.r(dx9Var);
                                wx9Var.l(!wx9Var.W, true);
                                return;
                            }
                            wx9Var.a0 = true;
                            pl.f3(dx9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wx9Var.T) {
                            wx9Var.k(!wx9Var.n0, true);
                            return;
                        } else {
                            wx9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wx9Var.j();
                        wx9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wx9Var.a;
                        wx9Var.j();
                        if (wx9Var.v0) {
                            if (wx9Var.g()) {
                                wx9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                wx9Var.m(true, true);
                                return;
                            } else {
                                if (wx9Var.S == wx9Var.h()) {
                                    wx9Var.m(true, true);
                                }
                                if (wx9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wx9Var.j();
                        nd5.g1(wx9Var.getContext(), new dx9(wx9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new nx9(this));
        frameLayout.addView(textureView, j0f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(pl.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, j0f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(mo2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, j0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        vx9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mo2.o(-16777216, 204), mo2.o(-16777216, 102), 0}));
        vx9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.o(-16777216, 204), mo2.o(-16777216, 102), 0}));
        vx9Var.addView(view2);
        nsa nsaVar = new nsa(launchActivity, w73Var);
        this.F = nsaVar;
        nsaVar.setOccupyStatusBar(false);
        nsaVar.setForceSkipTouches(true);
        nsaVar.setTitleColor(-1);
        nsaVar.setSubtitleColor(mo2.o(-1, 179));
        nsaVar.c0(-1, false);
        nsaVar.b0(mo2.o(-1, 42), false);
        nsaVar.setBackButtonImage(2131231246);
        h35 h35Var = new h35();
        h35Var.a(-14933463);
        h35 h35Var2 = h35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            tx9 tx9Var = new tx9(new pl9(vx9Var, (byte) 11));
            this.s = tx9Var;
            h35Var2 = tx9Var;
        }
        ?? jm0Var = new jm0(h35Var2, h35Var2, h35Var2);
        n25Var.i(vx9Var);
        jm0Var.j = n25Var;
        jm0Var.k = true;
        rr rrVar = new rr(this, (byte) 6);
        mm0 mm0Var = new mm0(w73Var);
        mm0Var.e = new pl9(rrVar, (byte) 12);
        mm0Var.f(0, 0);
        mm0Var.e(0, 0);
        mm0Var.d(0, 0);
        nsaVar.a0 = jm0Var;
        nsaVar.b0 = mm0Var;
        nsaVar.B();
        wsa wsaVar = new wsa(launchActivity);
        this.K = wsaVar;
        wsaVar.setOnShownChanged(new zm0((byte) 25));
        nsaVar.setMenuOverlayProvider(new wg0(this, (byte) 6));
        tsa D = nsaVar.D();
        D.a(1, 2131232437).setContentDescription(ag6.M0(2131754803, null));
        boolean W = ne2.W(chat);
        usa a = D.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(ag6.M0(2131754834, null));
        this.N = a.e(9, 2131232211, ag6.M0(2131742930, null));
        if (W) {
            i = 2131743078;
        } else {
            i = 2131742977;
        }
        this.O = a.e(10, 2131232124, ag6.M0(i, null));
        this.P = a.e(11, 2131232439, ag6.M0(2131742941, null));
        if (W) {
            i2 = 2131743074;
        } else {
            i2 = 2131742973;
        }
        b8 e = a.e(12, 2131232095, ag6.M0(i2, null));
        this.Q = e;
        int v0 = lvb.v0(lvb.q7, w73Var);
        e.d(v0, v0);
        nsaVar.setActionBarMenuOnItemClick(new px9(this));
        vx9Var.addView(nsaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        rr rrVar2 = new rr(this, (byte) 6);
        mm0 mm0Var2 = new mm0(w73Var);
        mm0Var2.e = new pl9(rrVar2, (byte) 12);
        mm0Var2.f(0, 0);
        mm0Var2.e(0, 0);
        mm0Var2.d(0, 0);
        hi2 hi2Var = new hi2(launchActivity, 2131232443, jm0Var, mm0Var2, ag6.M0(2131743030, null));
        this.H = hi2Var;
        hi2Var.setOnClickListener(new View.OnClickListener(this) {
            public final wx9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                wx9 wx9Var = this.b;
                switch (b) {
                    case 0:
                        dx9 dx9Var = wx9Var.Z;
                        if (wx9Var.g()) {
                            if (wx9Var.a0) {
                                wx9Var.a0 = false;
                                pl.r(dx9Var);
                                wx9Var.l(!wx9Var.W, true);
                                return;
                            }
                            wx9Var.a0 = true;
                            pl.f3(dx9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wx9Var.T) {
                            wx9Var.k(!wx9Var.n0, true);
                            return;
                        } else {
                            wx9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wx9Var.j();
                        wx9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wx9Var.a;
                        wx9Var.j();
                        if (wx9Var.v0) {
                            if (wx9Var.g()) {
                                wx9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                wx9Var.m(true, true);
                                return;
                            } else {
                                if (wx9Var.S == wx9Var.h()) {
                                    wx9Var.m(true, true);
                                }
                                if (wx9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wx9Var.j();
                        nd5.g1(wx9Var.getContext(), new dx9(wx9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        rr rrVar3 = new rr(this, (byte) 6);
        mm0 mm0Var3 = new mm0(w73Var);
        mm0Var3.e = new pl9(rrVar3, (byte) 12);
        mm0Var3.f(0, 0);
        mm0Var3.e(0, 0);
        mm0Var3.d(0, 0);
        hi2 hi2Var2 = new hi2(launchActivity, 2131232831, jm0Var, mm0Var3, ag6.M0(2131742971, null));
        this.I = hi2Var2;
        hi2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final wx9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                wx9 wx9Var = this.b;
                switch (b) {
                    case 0:
                        dx9 dx9Var = wx9Var.Z;
                        if (wx9Var.g()) {
                            if (wx9Var.a0) {
                                wx9Var.a0 = false;
                                pl.r(dx9Var);
                                wx9Var.l(!wx9Var.W, true);
                                return;
                            }
                            wx9Var.a0 = true;
                            pl.f3(dx9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wx9Var.T) {
                            wx9Var.k(!wx9Var.n0, true);
                            return;
                        } else {
                            wx9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wx9Var.j();
                        wx9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wx9Var.a;
                        wx9Var.j();
                        if (wx9Var.v0) {
                            if (wx9Var.g()) {
                                wx9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                wx9Var.m(true, true);
                                return;
                            } else {
                                if (wx9Var.S == wx9Var.h()) {
                                    wx9Var.m(true, true);
                                }
                                if (wx9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wx9Var.j();
                        nd5.g1(wx9Var.getContext(), new dx9(wx9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        gx9 gx9Var = new gx9(mo2.o(mo2.k(lvb.w0(null, lvb.uh, false), -14933463), 191));
        mm0 mm0Var4 = new mm0(w73Var);
        mm0Var4.e = new pl9(gx9Var, (byte) 12);
        mm0Var4.f(0, 0);
        mm0Var4.e(0, 0);
        mm0Var4.d(0, 0);
        hi2 hi2Var3 = new hi2(launchActivity, 2131232442, jm0Var, mm0Var4, ag6.M0(2131742957, null));
        hi2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final wx9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                wx9 wx9Var = this.b;
                switch (b) {
                    case 0:
                        dx9 dx9Var = wx9Var.Z;
                        if (wx9Var.g()) {
                            if (wx9Var.a0) {
                                wx9Var.a0 = false;
                                pl.r(dx9Var);
                                wx9Var.l(!wx9Var.W, true);
                                return;
                            }
                            wx9Var.a0 = true;
                            pl.f3(dx9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (wx9Var.T) {
                            wx9Var.k(!wx9Var.n0, true);
                            return;
                        } else {
                            wx9Var.m(true, true);
                            return;
                        }
                    case 1:
                        wx9Var.j();
                        wx9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = wx9Var.a;
                        wx9Var.j();
                        if (wx9Var.v0) {
                            if (wx9Var.g()) {
                                wx9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                wx9Var.m(true, true);
                                return;
                            } else {
                                if (wx9Var.S == wx9Var.h()) {
                                    wx9Var.m(true, true);
                                }
                                if (wx9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        wx9Var.j();
                        nd5.g1(wx9Var.getContext(), new dx9(wx9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(hi2Var, j0f.o(104, 92));
        linearLayout.addView(hi2Var2, j0f.o(104, 92));
        linearLayout.addView(hi2Var3, j0f.o(104, 92));
        vx9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        vx9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        vx9Var.addView(wsaVar, new FrameLayout.LayoutParams(-1, -1));
        jx9 jx9Var = new jx9(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(vx9Var, jx9Var);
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

    public static void o(qd qdVar) {
        qdVar.j(lvb.w0(null, lvb.lh, false));
        qdVar.show();
        qdVar.o(lvb.w0(null, lvb.eh, false));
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
        nsa nsaVar = this.F;
        nsaVar.setAlpha(f);
        nsaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = lvb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(lvb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = lvb.eh;
        editTextBoldCursor.setTextColor(lvb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(lvb.w0(null, lvb.fh, false));
        editTextBoldCursor.setCursorColor(lvb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, j0f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = rt7.x2;
        le2 le2Var = this.c;
        if (i == i5) {
            if (le2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (le2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == rt7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == le2Var.c) {
                s();
            }
        } else if (i == rt7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = ne2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743045;
                    } else {
                        i4 = 2131742912;
                    }
                    M0 = ag6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = a10.k(new StringBuilder(ag6.M0(2131751062, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743071;
                    } else {
                        i3 = 2131742963;
                    }
                    M0 = ag6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                qd qdVar = c.a;
                qdVar.S = ag6.M0(2131742899, null);
                qdVar.U = M0;
                c.j(ag6.M0(2131747505, null), null);
                c.i(new hx9(this, (byte) 1));
                try {
                    o(qdVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == rt7.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        pl.r(this.q0);
        this.a0 = false;
        pl.r(this.Z);
        pl.r(this.M0);
        pl.r(this.N0);
        pl.r(this.O0);
        rx9 rx9Var = this.K0;
        if (rx9Var != null) {
            rx9Var.dismiss();
        }
        dx9 dx9Var = new dx9(this, (byte) 0);
        vx9 vx9Var = this.f;
        wx9 wx9Var = vx9Var.P;
        wx9Var.H0 = true;
        wx9Var.u();
        if (!wx9Var.T && vx9Var.getHeight() != 0) {
            vx9Var.a(vx9Var.getHeight() - wx9Var.e0, 250L, dx9Var);
        } else {
            vx9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(dx9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        pl.r(this.q0);
        this.a0 = false;
        pl.r(this.Z);
        pl.r(this.M0);
        pl.r(this.N0);
        pl.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        rt7.f(i).n(this, rt7.x2);
        rt7.f(i2).n(this, rt7.O0);
        rt7.f(i2).n(this, rt7.V);
        rt7.e().n(this, rt7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        dx9 dx9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(dx9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        nd5.p5 = false;
        rt7.e().k(rt7.G2, new Object[0]);
        ue5.k(launchActivity);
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
        kh7 s1 = kh7.s1(i);
        String K = ne2.K(this.d, false);
        if (ne2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                p = null;
            } else {
                p = wx6.p(s1.P2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            le2 le2Var = this.c;
            exportgroupcallinvite.call = le2Var.h(le2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new cq7(this, p, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(wx6.p(s1.P2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = kh7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new cq7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (pl.Q1() || this.S == h()) {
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
                if (ne2.W(this.d)) {
                    i = 2131743073;
                } else {
                    i = 2131742965;
                }
                str2 = ag6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            rx9 rx9Var = new rx9(this, getContext(), str2, str);
            this.K0 = rx9Var;
            rx9Var.j2 = new vp8(this, (byte) 12);
            rx9Var.setOnDismissListener(new hx9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        dx9 dx9Var = this.q0;
        pl.r(dx9Var);
        if (this.T && this.n0 && !this.J0) {
            pl.f3(dx9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx9.k(boolean, boolean):void");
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
                this.Y.setInterpolator(j63.f);
                this.Y.addUpdateListener(new fx9(this, (byte) 2));
                this.Y.addListener(new qx9(this, (byte) 0));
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
        pl.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        vx9 vx9Var = this.f;
        vx9Var.i();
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
        if (z2 && vx9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(j63.f);
            this.V.addUpdateListener(new fx9(this, (byte) 0));
            this.V.addListener(new qx9(this, (byte) 1));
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
        hm0 hm0Var = (hm0) this.H.c;
        hm0Var.updateColors();
        hm0Var.invalidateSelf();
        hm0 hm0Var2 = (hm0) this.I.c;
        hm0Var2.updateColors();
        hm0Var2.invalidateSelf();
        u();
        a(this.o0);
        vx9 vx9Var = this.f;
        vx9Var.requestLayout();
        vx9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        wsa wsaVar = this.K;
        if (wsaVar.I) {
            wsaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        rbf uadVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        vx9 vx9Var = this.f;
        setContentView(vx9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = e21.a;
        attributes.flags = i | (-2147278464);
        pl.h2();
        pl.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        vx9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        nbf.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        vp8 vp8Var = new vp8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            uadVar = new wad(window, vp8Var);
        } else if (i3 >= 30) {
            uadVar = new wad(window, vp8Var);
        } else if (i3 >= 26) {
            uadVar = new uad(window, vp8Var);
        } else {
            uadVar = new uad(window, vp8Var);
        }
        uadVar.b();
        uadVar.d();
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
            this.y0.addUpdateListener(new fx9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        le2 le2Var = this.c;
        boolean z = le2Var.w;
        b8 b8Var = this.P;
        if (z) {
            b8Var.setSubtext(pl.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - le2Var.b.record_start_date, false, false));
            pl.f3(this.O0, 1000L);
            return;
        }
        b8Var.setSubtext(null);
    }

    public final void r() {
        int i;
        int i2;
        float f;
        boolean g = g();
        if (g) {
            i = 2131232833;
        } else {
            i = 2131232831;
        }
        if (!this.v0) {
            i2 = 2131742985;
        } else if (g) {
            i2 = 2131742953;
        } else {
            i2 = 2131742971;
        }
        String M0 = ag6.M0(i2, null);
        hi2 hi2Var = this.I;
        ((ImageView) hi2Var.b).setImageResource(i);
        ((TextView) hi2Var.d).setText(M0);
        hi2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) hi2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        hi2Var.setAlpha(f);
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
        kh7 s1 = kh7.s1(this.b.a);
        le2 le2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(le2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(le2Var.b.title)) {
            str = le2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        nsa nsaVar = this.F;
        if (!TextUtils.equals(nsaVar.getTitle(), str)) {
            nsaVar.setTitle(str);
        }
        if (nsaVar.getTitleTextView() != null && (nsaVar.getTitleTextView().getRightDrawable() == null || this.w0 != le2Var.w)) {
            this.w0 = le2Var.w;
            nsaVar.getTitleTextView().i(null);
            nsaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        nsaVar.setSubtitle(ag6.G(le2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = ne2.w(14, this.d);
        if (!ne2.t0(this.d) && !ne2.y(3, this.d)) {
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
        b8 b8Var = this.P;
        b8Var.setVisibility(i3);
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
        if (le2Var.w) {
            i5 = 2131742916;
        } else {
            i5 = 2131742941;
        }
        b8Var.setText(ag6.M0(i5, null));
        if (ne2.t0(this.d) || (ne2.N(this.d) && ne2.w(3, this.d))) {
            z2 = true;
        }
        hi2 hi2Var = this.H;
        ((ImageView) hi2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        hi2Var.setAlpha(f);
        pl.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        zk8 zk8Var;
        super.show();
        k5 k5Var = this.b;
        rt7.f(k5Var.a).a(this, rt7.x2);
        rt7.f(k5Var.a).a(this, rt7.O0);
        rt7.f(k5Var.a).a(this, rt7.V);
        rt7.e().a(this, rt7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        by9 by9Var = by9.w;
        if (by9Var != null && (zk8Var = by9Var.a) != null && zk8Var.g()) {
            by9 by9Var2 = by9.w;
            if (by9Var2.a != null) {
                xk8 xk8Var = by9Var2.e;
                by9Var2.e = null;
                by9Var2.b.a = null;
                by9Var2.a.a(new xx9(by9Var2, xk8Var, (byte) 0));
                pl.e3(new cl6((byte) 22));
            }
        }
        nd5.p5 = true;
        rt7.e().k(rt7.G2, new Object[0]);
        ue5.k(this.a);
        this.f.O = true;
        v();
        s();
        pl.f3(this.M0, 15000L);
        pl.f3(this.N0, 2000L);
    }

    public final void t() {
        rbf uadVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        vp8 vp8Var = new vp8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            uadVar = new wad(window, vp8Var);
        } else if (i >= 30) {
            uadVar = new wad(window, vp8Var);
        } else if (i >= 26) {
            uadVar = new uad(window, vp8Var);
        } else {
            uadVar = new uad(window, vp8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        uadVar.c(z);
        if (g() && !this.n0) {
            uadVar.a();
        } else {
            uadVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            vx9 vx9Var = this.f;
            if (vx9Var.isShown() && vx9Var.getAlpha() >= 1.0f && vx9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || vx9Var.g() <= 0)) {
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
