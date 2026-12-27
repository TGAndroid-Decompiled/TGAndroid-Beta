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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class y8a extends Dialog implements a38, VoIPService.StateListener {
    public static y8a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final n4b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final zk2 K;
    public boolean K0;
    public final zk2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final w4b N;
    public t8a N0;
    public final s23 O;
    public final f8a O0;
    public final u4b P;
    public final f8a P0;
    public final c8 Q;
    public final f8a Q0;
    public final c8 R;
    public final f8a R0;
    public final c8 S;
    public final n8a S0;
    public final c8 T;
    public t26 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final wg2 c;
    public final f8a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final ua3 e;
    public float e0;
    public final x8a f;
    public float f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final TextureView n;
    public ValueAnimator n0;
    public z8b o0;
    public boolean p0;
    public boolean q0;
    public final ea5 r;
    public float r0;
    public final v8a s;
    public ValueAnimator s0;
    public final f8a t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    public y8a(LaunchActivity launchActivity, k5 k5Var, wg2 wg2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        ua3 ua3Var = new ua3();
        this.e = ua3Var;
        ea5 ea5Var = new ea5();
        this.r = ea5Var;
        this.O = new s23(this);
        this.U = t26.e;
        this.c0 = new f8a(this, (byte) 6);
        this.k0 = an.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new f8a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new f8a(this, (byte) 1);
        this.P0 = new f8a(this, (byte) 2);
        this.Q0 = new f8a(this, (byte) 3);
        this.R0 = new f8a(this, (byte) 4);
        this.S0 = new n8a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = wg2Var;
        this.d = chat;
        ArrayList arrayList = wg2Var.f;
        if (!arrayList.isEmpty() && ((xg2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((xg2) arrayList.get(0)).c;
        }
        x8a x8aVar = new x8a(this, launchActivity);
        this.f = x8aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new o8a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final y8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                y8a y8aVar = this.b;
                switch (b) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (y8aVar.g()) {
                            if (y8aVar.d0) {
                                y8aVar.d0 = false;
                                an.r(f8aVar);
                                y8aVar.l(!y8aVar.Z, true);
                                return;
                            }
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (y8aVar.W) {
                            y8aVar.k(!y8aVar.q0, true);
                            return;
                        } else {
                            y8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (y8aVar.g()) {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (an.S1()) {
                                y8aVar.m(true, true);
                                return;
                            } else {
                                if (y8aVar.V == y8aVar.h()) {
                                    y8aVar.m(true, true);
                                }
                                if (y8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new p8a(this));
        frameLayout.addView(textureView, tzg.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(an.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, tzg.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(gr2.p(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        x8aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gr2.p(-16777216, 204), gr2.p(-16777216, 102), 0}));
        x8aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.p(-16777216, 204), gr2.p(-16777216, 102), 0}));
        x8aVar.addView(view2);
        n4b n4bVar = new n4b(launchActivity, ua3Var);
        this.I = n4bVar;
        n4bVar.setOccupyStatusBar(false);
        n4bVar.setForceSkipTouches(true);
        n4bVar.setTitleColor(-1);
        n4bVar.setSubtitleColor(gr2.p(-1, 179));
        n4bVar.d0(-1, false);
        n4bVar.c0(gr2.p(-1, 42), false);
        n4bVar.setBackButtonImage(2131231249);
        bb5 bb5Var = new bb5();
        bb5Var.a(-14933463);
        bb5 bb5Var2 = bb5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            v8a v8aVar = new v8a(new ui9(x8aVar, (byte) 17));
            this.s = v8aVar;
            bb5Var2 = v8aVar;
        }
        ?? go0Var = new go0(bb5Var2, bb5Var2, bb5Var2);
        ea5Var.i(x8aVar);
        go0Var.j = ea5Var;
        go0Var.k = true;
        w69 w69Var = new w69(this, (byte) 1);
        jo0 jo0Var = new jo0(ua3Var);
        jo0Var.e = new ui9(w69Var, (byte) 18);
        jo0Var.f(0, 0);
        jo0Var.e(0, 0);
        jo0Var.d(0, 0);
        n4bVar.d0 = go0Var;
        n4bVar.e0 = jo0Var;
        n4bVar.C();
        w4b w4bVar = new w4b(launchActivity);
        this.N = w4bVar;
        w4bVar.setOnShownChanged(new wo0((byte) 24));
        n4bVar.setMenuOverlayProvider(new pi0(this, (byte) 6));
        t4b E = n4bVar.E();
        E.a(1, 2131232444).setContentDescription(qo6.M0(2131754803, null));
        boolean W = yg2.W(chat);
        u4b a = E.a(2, 2131231253);
        this.P = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        this.Q = a.e(9, 2131232218, qo6.M0(2131742782, null));
        if (W) {
            i = 2131742930;
        } else {
            i = 2131742829;
        }
        this.R = a.e(10, 2131232131, qo6.M0(i, null));
        this.S = a.e(11, 2131232446, qo6.M0(2131742793, null));
        if (W) {
            i2 = 2131742926;
        } else {
            i2 = 2131742825;
        }
        c8 e = a.e(12, 2131232102, qo6.M0(i2, null));
        this.T = e;
        int u0 = ord.u0(ord.k7, ua3Var);
        e.d(u0, u0);
        n4bVar.setActionBarMenuOnItemClick(new r8a(this));
        x8aVar.addView(n4bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        w69 w69Var2 = new w69(this, (byte) 1);
        jo0 jo0Var2 = new jo0(ua3Var);
        jo0Var2.e = new ui9(w69Var2, (byte) 18);
        jo0Var2.f(0, 0);
        jo0Var2.e(0, 0);
        jo0Var2.d(0, 0);
        zk2 zk2Var = new zk2(launchActivity, 2131232450, go0Var, jo0Var2, qo6.M0(2131742882, null));
        this.K = zk2Var;
        zk2Var.setOnClickListener(new View.OnClickListener(this) {
            public final y8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                y8a y8aVar = this.b;
                switch (b) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (y8aVar.g()) {
                            if (y8aVar.d0) {
                                y8aVar.d0 = false;
                                an.r(f8aVar);
                                y8aVar.l(!y8aVar.Z, true);
                                return;
                            }
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (y8aVar.W) {
                            y8aVar.k(!y8aVar.q0, true);
                            return;
                        } else {
                            y8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (y8aVar.g()) {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (an.S1()) {
                                y8aVar.m(true, true);
                                return;
                            } else {
                                if (y8aVar.V == y8aVar.h()) {
                                    y8aVar.m(true, true);
                                }
                                if (y8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        w69 w69Var3 = new w69(this, (byte) 1);
        jo0 jo0Var3 = new jo0(ua3Var);
        jo0Var3.e = new ui9(w69Var3, (byte) 18);
        jo0Var3.f(0, 0);
        jo0Var3.e(0, 0);
        jo0Var3.d(0, 0);
        zk2 zk2Var2 = new zk2(launchActivity, 2131232839, go0Var, jo0Var3, qo6.M0(2131742823, null));
        this.L = zk2Var2;
        zk2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final y8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                y8a y8aVar = this.b;
                switch (b) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (y8aVar.g()) {
                            if (y8aVar.d0) {
                                y8aVar.d0 = false;
                                an.r(f8aVar);
                                y8aVar.l(!y8aVar.Z, true);
                                return;
                            }
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (y8aVar.W) {
                            y8aVar.k(!y8aVar.q0, true);
                            return;
                        } else {
                            y8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (y8aVar.g()) {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (an.S1()) {
                                y8aVar.m(true, true);
                                return;
                            } else {
                                if (y8aVar.V == y8aVar.h()) {
                                    y8aVar.m(true, true);
                                }
                                if (y8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        i8a i8aVar = new i8a(gr2.p(gr2.l(ord.v0(null, ord.mh, false), -14933463), 191));
        jo0 jo0Var4 = new jo0(ua3Var);
        jo0Var4.e = new ui9(i8aVar, (byte) 18);
        jo0Var4.f(0, 0);
        jo0Var4.e(0, 0);
        jo0Var4.d(0, 0);
        zk2 zk2Var3 = new zk2(launchActivity, 2131232449, go0Var, jo0Var4, qo6.M0(2131742809, null));
        zk2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final y8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                y8a y8aVar = this.b;
                switch (b) {
                    case 0:
                        f8a f8aVar = y8aVar.c0;
                        if (y8aVar.g()) {
                            if (y8aVar.d0) {
                                y8aVar.d0 = false;
                                an.r(f8aVar);
                                y8aVar.l(!y8aVar.Z, true);
                                return;
                            }
                            y8aVar.d0 = true;
                            an.i3(f8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (y8aVar.W) {
                            y8aVar.k(!y8aVar.q0, true);
                            return;
                        } else {
                            y8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        y8aVar.j();
                        y8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = y8aVar.a;
                        y8aVar.j();
                        if (y8aVar.y0) {
                            if (y8aVar.g()) {
                                y8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (an.S1()) {
                                y8aVar.m(true, true);
                                return;
                            } else {
                                if (y8aVar.V == y8aVar.h()) {
                                    y8aVar.m(true, true);
                                }
                                if (y8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        y8aVar.j();
                        pl5.h1(y8aVar.getContext(), new f8a(y8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(zk2Var, tzg.o(104, 92));
        linearLayout.addView(zk2Var2, tzg.o(104, 92));
        linearLayout.addView(zk2Var3, tzg.o(104, 92));
        x8aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        x8aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        x8aVar.addView(w4bVar, new FrameLayout.LayoutParams(-1, -1));
        l8a l8aVar = new l8a(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(x8aVar, l8aVar);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        z = (sharedInstance == null || sharedInstance.getCallState() != 3) ? false : z;
        this.y0 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.A0 = f;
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

    public static void o(df dfVar) {
        dfVar.k(ord.v0(null, ord.dh, false));
        dfVar.show();
        dfVar.p(ord.v0(null, ord.Wg, false));
    }

    public final void a(float f) {
        int i;
        int i2;
        this.r0 = f;
        int i3 = 0;
        if (f <= 0.0f) {
            i = 4;
        } else {
            i = 0;
        }
        n4b n4bVar = this.I;
        n4bVar.setAlpha(f);
        n4bVar.setVisibility(i);
        LinearLayout linearLayout = this.J;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.X;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.H;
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
        alertDialog$Builder.a.M = ord.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(ord.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = ord.Wg;
        editTextBoldCursor.setTextColor(ord.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(ord.v0(null, ord.Xg, false));
        editTextBoldCursor.setCursorColor(ord.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, tzg.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = e38.x2;
        wg2 wg2Var = this.c;
        if (i == i5) {
            if (wg2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (wg2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == e38.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == wg2Var.c) {
                s();
            }
        } else if (i == e38.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = yg2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131742897;
                    } else {
                        i4 = 2131742764;
                    }
                    M0 = qo6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = w50.k(new StringBuilder(qo6.M0(2131751028, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131742923;
                    } else {
                        i3 = 2131742815;
                    }
                    M0 = qo6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                df dfVar = c.a;
                dfVar.V = qo6.M0(2131742751, null);
                dfVar.X = M0;
                c.j(qo6.M0(2131747396, null), null);
                c.i(new j8a(this, (byte) 1));
                try {
                    o(dfVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == e38.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        an.r(this.t0);
        this.d0 = false;
        an.r(this.c0);
        an.r(this.P0);
        an.r(this.Q0);
        an.r(this.R0);
        t8a t8aVar = this.N0;
        if (t8aVar != null) {
            t8aVar.dismiss();
        }
        f8a f8aVar = new f8a(this, (byte) 0);
        x8a x8aVar = this.f;
        y8a y8aVar = x8aVar.S;
        y8aVar.K0 = true;
        y8aVar.u();
        if (!y8aVar.W && x8aVar.getHeight() != 0) {
            x8aVar.a(x8aVar.getHeight() - y8aVar.h0, 250L, f8aVar);
        } else {
            x8aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(f8aVar).start();
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        an.r(this.t0);
        this.d0 = false;
        an.r(this.c0);
        an.r(this.P0);
        an.r(this.Q0);
        an.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        e38.f(i).n(this, e38.x2);
        e38.f(i2).n(this, e38.O0);
        e38.f(i2).n(this, e38.V);
        e38.e().n(this, e38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        f8a f8aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(f8aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        pl5.s5 = false;
        e38.e().k(e38.G2, new Object[0]);
        wm5.k(launchActivity);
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
        kq7 w1 = kq7.w1(i);
        String K = yg2.K(this.d, false);
        if (yg2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                p = null;
            } else {
                p = qz6.p(w1.S2, "/", K, new StringBuilder());
            }
            ?? tLMethod = new TLMethod();
            wg2 wg2Var = this.c;
            tLMethod.call = wg2Var.h(wg2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pk7(this, p, (byte) 20));
        } else if (!TextUtils.isEmpty(K)) {
            i(qz6.p(w1.S2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull P0 = w1.P0(this.d.id);
            if (P0 != null && (tL_chatInviteExported = P0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(P0.exported_invite.link, true);
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = kq7.p1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new pk7(this, P0, (byte) 21));
        }
    }

    public final boolean g() {
        if (this.W) {
            if (an.S1() || this.V == h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean h() {
        float f = this.w0;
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
        if (!this.M0 && !TextUtils.isEmpty(str) && this.N0 == null) {
            if (z) {
                if (yg2.W(this.d)) {
                    i = 2131742925;
                } else {
                    i = 2131742817;
                }
                str2 = qo6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            t8a t8aVar = new t8a(this, getContext(), str2, str);
            this.N0 = t8aVar;
            t8aVar.m2 = new c89(this, (byte) 10);
            t8aVar.setOnDismissListener(new j8a(this, (byte) 0));
            this.N0.show();
        }
    }

    public final void j() {
        f8a f8aVar = this.t0;
        an.r(f8aVar);
        if (this.W && this.q0 && !this.M0) {
            an.i3(f8aVar, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8a.k(boolean, boolean):void");
    }

    public final void l(boolean z, boolean z2) {
        float f;
        this.Z = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.a0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b0 = ofFloat;
                ofFloat.setDuration(250L);
                this.b0.setInterpolator(d93.f);
                this.b0.addUpdateListener(new h8a(this, (byte) 2));
                this.b0.addListener(new s8a(this, (byte) 0));
                this.b0.start();
                return;
            }
        }
        if (this.a0 != f) {
            this.a0 = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.W == z) {
            return;
        }
        this.W = z;
        this.d0 = false;
        an.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        x8a x8aVar = this.f;
        x8aVar.i();
        this.N.a(false);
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
        if (z2 && x8aVar.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(d93.f);
            this.Y.addUpdateListener(new h8a(this, (byte) 0));
            this.Y.addListener(new s8a(this, (byte) 1));
            this.Y.start();
        } else {
            n(f);
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.i0();
        eo0 eo0Var = (eo0) this.K.c;
        eo0Var.updateColors();
        eo0Var.invalidateSelf();
        eo0 eo0Var2 = (eo0) this.L.c;
        eo0Var2.updateColors();
        eo0Var2.invalidateSelf();
        u();
        a(this.r0);
        x8a x8aVar = this.f;
        x8aVar.requestLayout();
        x8aVar.invalidate();
    }

    @Override
    public final void onBackPressed() {
        w4b w4bVar = this.N;
        if (w4bVar.L) {
            w4bVar.a(true);
        } else if (this.W) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        mbh x9fVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        x8a x8aVar = this.f;
        setContentView(x8aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = a41.a;
        attributes.flags = i | (-2147278464);
        an.j2();
        an.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        x8aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        kbh.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.p0 = z2;
        g9a g9aVar = new g9a(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            x9fVar = new z9f(window, g9aVar);
        } else if (i3 >= 30) {
            x9fVar = new z9f(window, g9aVar);
        } else if (i3 >= 26) {
            x9fVar = new x9f(window, g9aVar);
        } else {
            x9fVar = new x9f(window, g9aVar);
        }
        x9fVar.d();
        x9fVar.f();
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
        if (!this.x0 && (sharedInstance == null || sharedInstance.getCallState() != 3)) {
            z = false;
        } else {
            z = true;
        }
        if (this.y0 != z) {
            this.y0 = z;
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.A0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.B0 = ofFloat;
            ofFloat.setDuration(300L);
            this.B0.addUpdateListener(new h8a(this, (byte) 3));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        wg2 wg2Var = this.c;
        boolean z = wg2Var.w;
        c8 c8Var = this.S;
        if (z) {
            c8Var.setSubtext(an.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - wg2Var.b.record_start_date, false, false));
            an.i3(this.R0, 1000L);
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
            i = 2131232841;
        } else {
            i = 2131232839;
        }
        if (!this.y0) {
            i2 = 2131742837;
        } else if (g) {
            i2 = 2131742805;
        } else {
            i2 = 2131742823;
        }
        String M0 = qo6.M0(i2, null);
        zk2 zk2Var = this.L;
        ((ImageView) zk2Var.b).setImageResource(i);
        ((TextView) zk2Var.d).setText(M0);
        zk2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) zk2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        zk2Var.setAlpha(f);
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
        kq7 w1 = kq7.w1(this.b.a);
        wg2 wg2Var = this.c;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(wg2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (!TextUtils.isEmpty(wg2Var.b.title)) {
            str = wg2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        n4b n4bVar = this.I;
        if (!TextUtils.equals(n4bVar.getTitle(), str)) {
            n4bVar.setTitle(str);
        }
        if (n4bVar.getTitleTextView() != null && (n4bVar.getTitleTextView().getRightDrawable() == null || this.z0 != wg2Var.w)) {
            this.z0 = wg2Var.w;
            n4bVar.getTitleTextView().i(null);
            n4bVar.getTitleTextView().i(this.O);
        }
        boolean z2 = false;
        n4bVar.setSubtitle(qo6.G(wg2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = yg2.w(14, this.d);
        if (!yg2.t0(this.d) && !yg2.y(3, this.d)) {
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
        this.Q.setVisibility(i);
        if (w) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.R.setVisibility(i2);
        if (w) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var = this.S;
        c8Var.setVisibility(i3);
        if (w) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.T.setVisibility(i4);
        if (w || z) {
            i6 = 0;
        }
        this.P.setVisibility(i6);
        if (wg2Var.w) {
            i5 = 2131742768;
        } else {
            i5 = 2131742793;
        }
        c8Var.setText(qo6.M0(i5, null));
        if (yg2.t0(this.d) || (yg2.N(this.d) && yg2.w(3, this.d))) {
            z2 = true;
        }
        zk2 zk2Var = this.K;
        ((ImageView) zk2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        zk2Var.setAlpha(f);
        an.r(this.R0);
        q();
        p();
    }

    @Override
    public final void show() {
        hv8 hv8Var;
        super.show();
        k5 k5Var = this.b;
        e38.f(k5Var.a).a(this, e38.x2);
        e38.f(k5Var.a).a(this, e38.O0);
        e38.f(k5Var.a).a(this, e38.V);
        e38.e().a(this, e38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        c9a c9aVar = c9a.w;
        if (c9aVar != null && (hv8Var = c9aVar.a) != null && hv8Var.g()) {
            c9a c9aVar2 = c9a.w;
            if (c9aVar2.a != null) {
                fv8 fv8Var = c9aVar2.e;
                c9aVar2.e = null;
                c9aVar2.b.a = null;
                c9aVar2.a.a(new pu9(c9aVar2, fv8Var, (byte) 5));
                an.h3(new w07((byte) 20));
            }
        }
        pl5.s5 = true;
        e38.e().k(e38.G2, new Object[0]);
        wm5.k(this.a);
        this.f.R = true;
        v();
        s();
        an.i3(this.P0, 15000L);
        an.i3(this.Q0, 2000L);
    }

    public final void t() {
        mbh x9fVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        g9a g9aVar = new g9a(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            x9fVar = new z9f(window, g9aVar);
        } else if (i >= 30) {
            x9fVar = new z9f(window, g9aVar);
        } else if (i >= 26) {
            x9fVar = new x9f(window, g9aVar);
        } else {
            x9fVar = new x9f(window, g9aVar);
        }
        if (!this.W && this.p0 && this.f.g() > this.U.b / 2) {
            z = true;
        } else {
            z = false;
        }
        x9fVar.e(z);
        if (g() && !this.q0) {
            x9fVar.a();
        } else {
            x9fVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.M0 && !this.K0) {
            x8a x8aVar = this.f;
            if (x8aVar.isShown() && x8aVar.getAlpha() >= 1.0f && x8aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || x8aVar.g() <= 0)) {
                z = true;
                if (z != this.J0 || (findViewById = this.a.findViewById(16908290)) == null) {
                }
                this.J0 = z;
                if (z) {
                    i = 4;
                }
                findViewById.setVisibility(i);
                return;
            }
        }
        z = false;
        if (z != this.J0) {
        }
    }

    public final void v() {
        boolean z;
        u();
        if (this.u0 != null && !this.L0 && !this.M0 && this.f.isShown()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.v0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.v0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.S0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (this.v0 && sharedInstance2 != null) {
                this.v0 = false;
                sharedInstance2.setRtmpStreamVideoOutput(null, null);
                return;
            }
            this.v0 = false;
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
