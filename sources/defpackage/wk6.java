package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import j$.util.Collection;
import j$.util.Comparator$CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class wk6 extends csa implements AdapterView.OnItemSelectedListener, kr7 {
    public final vh2 E;
    public byte F;
    public kz2 G;
    public final ArrayList H;
    public final HashMap I;
    public final HashMap J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public Toast R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final tk6 a;
    public boolean a0;
    public final tk6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public hd c0;
    public final bsb d;
    public hd d0;
    public final sy7 e;
    public boolean e0;
    public final sy7 f;
    public boolean f0;
    public hb7 g0;
    public final TextView h;
    public final xk6 h0;
    public final t96 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final vh2 y;

    public wk6(xk6 xk6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.h0 = xk6Var;
        this.F = (byte) 0;
        this.H = new ArrayList();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = 0;
        this.Q = 0L;
        this.T = -1;
        this.e0 = false;
        this.f0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        et2.s(textView, 1, 18.0f);
        if (xk6Var.G == 2) {
            i = 2131752511;
        } else {
            i = 2131742354;
        }
        textView.setText(ue6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView, vxe.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new wy5(this, context, (byte) 10));
        t96 t96Var = new t96(context, null);
        this.n = t96Var;
        if (xk6Var.G == 2) {
            i2 = 2131752512;
        } else {
            i2 = 2131744554;
        }
        t96Var.setText(ue6.M0(i2, null));
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(17);
        t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(t96Var, vxe.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new tl3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(lu3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232197);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, vxe.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, vxe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        sy7 sy7Var = new sy7(context, null);
        this.e = sy7Var;
        sy7Var.setText(ue6.M0(2131751711, null));
        sy7Var.addView(linearLayout, vxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        sy7Var.setForceUseCenter(true);
        sy7Var.setFocusable(true);
        sy7Var.setContentDescription(ue6.M0(2131751711, null));
        sy7Var.setOnFocusChangeListener(new ft0(this, (byte) 13));
        addView(sy7Var, vxe.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        sy7Var.setOnClickListener(new View.OnClickListener(this) {
            public final wk6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                p31 p31Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                wk6 wk6Var = this.b;
                switch (b) {
                    case 0:
                        xk6 xk6Var2 = wk6Var.h0;
                        if (xk6Var2.getParentActivity() != null) {
                            boolean z = !xk6Var2.E;
                            xk6Var2.E = z;
                            ((vh2) view).c(z, true);
                            boolean z2 = xk6Var2.E;
                            f56 f56Var = xk6Var2.a0;
                            if (z2) {
                                p31Var = new p31(f56Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743933;
                                i6 = 2131623992;
                            } else {
                                p31Var = new p31(f56Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743934;
                                i6 = 2131623991;
                            }
                            et2.u(str, i5, p31Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        xk6 xk6Var3 = wk6Var.h0;
                        if (xk6Var3.getParentActivity() != null) {
                            boolean z3 = !xk6Var3.F;
                            xk6Var3.F = z3;
                            ((vh2) view).c(z3, true);
                            if (xk6Var3.getConnectionsManager().isTestBackend() != xk6Var3.F) {
                                xk6Var3.getConnectionsManager().switchBackend(false);
                            }
                            wk6Var.r();
                            return;
                        }
                        return;
                    default:
                        oz2 oz2Var = new oz2(wk6Var.H, true);
                        oz2Var.r = new rk6(wk6Var);
                        wk6Var.h0.presentFragment(oz2Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        sy7 sy7Var2 = new sy7(context, null);
        this.f = sy7Var2;
        sy7Var2.addView(linearLayout2, vxe.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        sy7Var2.setText(ue6.M0(2131747007, null));
        addView(sy7Var2, vxe.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, vxe.o(-2, -2));
        tk6 tk6Var = new tk6(this, context, (byte) 0);
        this.a = tk6Var;
        tk6Var.setInputType(3);
        tk6Var.setCursorSize(gl.M(20.0f));
        tk6Var.setCursorWidth(1.5f);
        tk6Var.setPadding(gl.M(10.0f), 0, 0, 0);
        tk6Var.setTextSize(1, 16.0f);
        tk6Var.setMaxLines(1);
        tk6Var.setGravity(19);
        tk6Var.setImeOptions(268435461);
        tk6Var.setBackground(null);
        tk6Var.setShowSoftInputOnFocus(gl.B1());
        tk6Var.setContentDescription(ue6.M0(2131748486, null));
        linearLayout2.addView(tk6Var, vxe.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        tk6Var.addTextChangedListener(new uk6(this, (byte) 0));
        tk6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final wk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                wk6 wk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        kk6 kk6Var = wk6Var.h0.c0;
                        if (kk6Var != null) {
                            kk6Var.h.callOnClick();
                        } else {
                            wk6Var.h(null);
                        }
                        return true;
                    default:
                        tk6 tk6Var2 = wk6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        tk6Var2.requestFocus();
                        tk6Var2.setSelection(tk6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = vxe.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, gl.M(0.5f));
        linearLayout2.addView(view, k);
        tk6 tk6Var2 = new tk6(this, context, (byte) 1);
        this.b = tk6Var2;
        tk6Var2.setInputType(3);
        tk6Var2.setPadding(0, 0, 0, 0);
        tk6Var2.setCursorSize(gl.M(20.0f));
        tk6Var2.setCursorWidth(1.5f);
        tk6Var2.setTextSize(1, 16.0f);
        tk6Var2.setMaxLines(1);
        tk6Var2.setGravity(19);
        tk6Var2.setImeOptions(268435461);
        tk6Var2.setBackground(null);
        tk6Var2.setShowSoftInputOnFocus(gl.B1());
        tk6Var2.setContentDescription(ue6.M0(2131747007, null));
        linearLayout2.addView(tk6Var2, vxe.c(36.0f, -1));
        tk6Var2.addTextChangedListener(new cl2(this, (byte) 1));
        tk6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final wk6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                wk6 wk6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        kk6 kk6Var = wk6Var.h0.c0;
                        if (kk6Var != null) {
                            kk6Var.h.callOnClick();
                        } else {
                            wk6Var.h(null);
                        }
                        return true;
                    default:
                        tk6 tk6Var22 = wk6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        tk6Var22.requestFocus();
                        tk6Var22.setSelection(tk6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (xk6Var.y && xk6Var.G == 0) {
            vh2 vh2Var = new vh2(context, 2);
            this.y = vh2Var;
            vh2Var.e(ue6.M0(2131743941, "SyncContacts"), "", xk6Var.E, false, false);
            if (ue6.a0 && gl.N1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(vh2Var, vxe.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            vh2Var.setOnClickListener(new View.OnClickListener(this) {
                public final wk6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    p31 p31Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    wk6 wk6Var = this.b;
                    switch (b) {
                        case 0:
                            xk6 xk6Var2 = wk6Var.h0;
                            if (xk6Var2.getParentActivity() != null) {
                                boolean z = !xk6Var2.E;
                                xk6Var2.E = z;
                                ((vh2) view2).c(z, true);
                                boolean z2 = xk6Var2.E;
                                f56 f56Var = xk6Var2.a0;
                                if (z2) {
                                    p31Var = new p31(f56Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743933;
                                    i6 = 2131623992;
                                } else {
                                    p31Var = new p31(f56Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743934;
                                    i6 = 2131623991;
                                }
                                et2.u(str, i52, p31Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            xk6 xk6Var3 = wk6Var.h0;
                            if (xk6Var3.getParentActivity() != null) {
                                boolean z3 = !xk6Var3.F;
                                xk6Var3.F = z3;
                                ((vh2) view2).c(z3, true);
                                if (xk6Var3.getConnectionsManager().isTestBackend() != xk6Var3.F) {
                                    xk6Var3.getConnectionsManager().switchBackend(false);
                                }
                                wk6Var.r();
                                return;
                            }
                            return;
                        default:
                            oz2 oz2Var = new oz2(wk6Var.H, true);
                            oz2Var.r = new rk6(wk6Var);
                            wk6Var.h0.presentFragment(oz2Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = r11.a;
        if (xk6Var.G == 0) {
            vh2 vh2Var2 = new vh2(context, 2);
            this.E = vh2Var2;
            String M0 = ue6.M0(2131751563, null);
            boolean isTestBackend = xk6Var.getConnectionsManager().isTestBackend();
            xk6Var.F = isTestBackend;
            vh2Var2.e(M0, "", isTestBackend, false, false);
            addView(vh2Var2, vxe.t(-2, -1, 51, 16, 0, 16 + ((ue6.a0 && gl.N1()) ? i5 : 0), 0));
            i3 -= 24;
            vh2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final wk6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    p31 p31Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    wk6 wk6Var = this.b;
                    switch (b) {
                        case 0:
                            xk6 xk6Var2 = wk6Var.h0;
                            if (xk6Var2.getParentActivity() != null) {
                                boolean z2 = !xk6Var2.E;
                                xk6Var2.E = z2;
                                ((vh2) view2).c(z2, true);
                                boolean z22 = xk6Var2.E;
                                f56 f56Var = xk6Var2.a0;
                                if (z22) {
                                    p31Var = new p31(f56Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743933;
                                    i6 = 2131623992;
                                } else {
                                    p31Var = new p31(f56Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743934;
                                    i6 = 2131623991;
                                }
                                et2.u(str, i52, p31Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            xk6 xk6Var3 = wk6Var.h0;
                            if (xk6Var3.getParentActivity() != null) {
                                boolean z3 = !xk6Var3.F;
                                xk6Var3.F = z3;
                                ((vh2) view2).c(z3, true);
                                if (xk6Var3.getConnectionsManager().isTestBackend() != xk6Var3.F) {
                                    xk6Var3.getConnectionsManager().switchBackend(false);
                                }
                                wk6Var.r();
                                return;
                            }
                            return;
                        default:
                            oz2 oz2Var = new oz2(wk6Var.H, true);
                            oz2Var.r = new rk6(wk6Var);
                            wk6Var.h0.presentFragment(oz2Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !gl.N1()) {
            View space = new Space(context);
            space.setMinimumHeight(gl.M(i3));
            addView(space, vxe.o(-2, -2));
        }
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                ?? obj = new Object();
                obj.a = split[2];
                String str = split[0];
                obj.c = str;
                obj.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = ue6.i0(2131750473, obj.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(obj.d, i0)) {
                        obj.b = obj.a;
                        obj.a = i0;
                    }
                }
                this.H.add(0, obj);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(obj);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        Collections.sort(this.H, Comparator$CC.comparing(new j00((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        ConnectionsManager.getInstance(xk6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new vx3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            tk6 tk6Var3 = this.b;
            tk6Var3.setSelection(tk6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    public void setCountryButtonText(CharSequence charSequence) {
        int i;
        boolean z;
        float f;
        Context context = a.b;
        if (this.d.getCurrentView().getText() != null && charSequence == null) {
            i = 2130772021;
        } else {
            i = 2130772020;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(context, i);
        loadAnimation.setInterpolator(lu3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        bsb bsbVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        bsbVar.a(charSequence, z, false);
        sy7 sy7Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sy7Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == or7.l4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = or7.I2;
        if (i == i5) {
            xk6 xk6Var = this.h0;
            i3 = ((e) xk6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) xk6Var).currentAccount;
                or7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        this.N = false;
    }

    @Override
    public final void f() {
        int i;
        hb7 hb7Var = this.g0;
        if (hb7Var != null) {
            hb7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            or7.f(i).n(this, or7.I2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        hd hdVar = this.c0;
        if (hdVar != null) {
            hdVar.dismiss();
            this.c0 = null;
        }
        hd hdVar2 = this.d0;
        if (hdVar2 != null) {
            hdVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return ue6.M0(2131742344, "YourPhone");
    }

    @Override
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        TLRPC.TL_auth_sendCode tL_auth_sendCode;
        int i2;
        boolean z8;
        if (this.h0.getParentActivity() != null && !this.N && !this.h0.r0) {
            boolean z9 = r11.a;
            zd4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.O) {
                    Point point = gl.q;
                    if (point.x > point.y && !this.h0.s1() && this.h0.T.Q() > gl.M(20.0f)) {
                        xk6 xk6Var = this.h0;
                        xk6Var.U = new lk6(this, (byte) 1);
                        gl.u1(xk6Var.fragmentView);
                        return;
                    }
                    xk6 xk6Var2 = this.h0;
                    Context context = this.h0.fragmentView.getContext();
                    xk6 xk6Var3 = this.h0;
                    xk6Var2.c0 = new kk6(context, (ViewGroup) xk6Var3.fragmentView, xk6Var3.O, str2, new sq3(this));
                    kk6 kk6Var = this.h0.c0;
                    kk6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new jk6(kk6Var, (byte) 0));
                    duration.addUpdateListener(new gk6(kk6Var, (byte) 1));
                    duration.setInterpolator(q53.f);
                    duration.start();
                    return;
                }
                this.O = false;
                kk6 kk6Var2 = this.h0.c0;
                if (kk6Var2 != null) {
                    int i3 = kk6.G;
                    kk6Var2.a();
                }
                boolean M1 = gl.M1();
                if (M1) {
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i4 >= 26 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    xk6 xk6Var4 = this.h0;
                    z = M1;
                    if (xk6Var4.w) {
                        xk6Var4.r.clear();
                        if (!z3) {
                            this.h0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.h0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.h0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i4 >= 26) {
                            this.h0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.r.isEmpty()) {
                            SharedPreferences e1 = fg7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                            alertDialog$Builder.j(ue6.M0(2131751728, "Continue"), null);
                            int i5 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.U = ue6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.U = ue6.M0(2131754260, "AllowReadCall");
                                i5 = 2131624067;
                            } else {
                                alertDialog$Builder.a.U = ue6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i6 = etb.L5;
                            alertDialog$Builder.l(i5, 46, etb.w0(null, i6, false), null);
                            alertDialog$Builder.m(i6, null);
                            xk6 xk6Var5 = this.h0;
                            xk6Var5.h = xk6Var5.showDialog(alertDialog$Builder.a);
                            this.O = true;
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z = M1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.F == z2) {
                    this.h0.z1(ue6.M0(2131745788, null), ue6.M0(2131752091, "ChooseCountry"));
                    this.h0.y1(false, z2);
                    return;
                }
                String str3 = "";
                String h = pb8.h("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                xk6 xk6Var6 = this.h0;
                if (xk6Var6.G == 0 && (xk6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i7 = 0; i7 < 4; i7++) {
                        dgc h2 = dgc.h(i7);
                        if (h2.o() && PhoneNumberUtils.compare(h, h2.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                            xk6 xk6Var7 = this.h0;
                            if (isTestBackend == xk6Var7.F) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xk6Var7.getParentActivity());
                                alertDialog$Builder2.a.S = ue6.M0(2131689472, null);
                                alertDialog$Builder2.a.U = ue6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(ue6.M0(2131754689, "AccountSwitch"), new vg(this, i7, (byte) 13));
                                alertDialog$Builder2.g(ue6.M0(2131747548, "OK"), null);
                                this.h0.showDialog(alertDialog$Builder2.a);
                                this.h0.y1(false, true);
                                return;
                            }
                        }
                    }
                }
                ArrayList arrayList = null;
                TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
                if (z && z3 && z4 && z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tL_codeSettings.allow_flashcall = z6;
                if (z && z3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                tL_codeSettings.allow_missed_call = z7;
                boolean hasServices = b.b.hasServices();
                tL_codeSettings.allow_firebase = hasServices;
                tL_codeSettings.allow_app_hash = hasServices;
                if (this.h0.m0 || TextUtils.isEmpty(r11.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = a50.b();
                if (b != null) {
                    for (int i8 = 0; i8 < b.size(); i8++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i8)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = r11.a;
                            zd4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i8)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i8)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i9 = sharedPreferences.getInt("count", 0);
                if (i9 != 0) {
                    arrayList = new ArrayList();
                    int i10 = 0;
                    while (i10 < i9) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i10, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i10++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i11)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i12 = 0; i12 < Math.min(20, arrayList.size()); i12++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i12));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i13, Utilities.f(serializedData2.toByteArray()));
                        }
                        edit.apply();
                    }
                }
                if (tL_codeSettings.logout_tokens != null) {
                    tL_codeSettings.flags |= 64;
                }
                SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
                sharedPreferences4.edit().remove("sms_hash_code").apply();
                if (tL_codeSettings.allow_app_hash) {
                    SharedPreferences.Editor edit2 = sharedPreferences4.edit();
                    a.t();
                    edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
                } else {
                    sharedPreferences4.edit().remove("sms_hash").apply();
                }
                if (tL_codeSettings.allow_flashcall) {
                    try {
                        HashSet r1 = this.h0.r1();
                        if (!r1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(r1).anyMatch(new n26(h, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (dgc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        zd4.g(e2, true);
                    }
                }
                xk6 xk6Var8 = this.h0;
                if (xk6Var8.G != 2) {
                    i = ((e) xk6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
                    tL_auth_sendCode2.api_hash = r11.e;
                    tL_auth_sendCode2.api_id = r11.d;
                    tL_auth_sendCode2.phone_number = h;
                    tL_auth_sendCode2.settings = tL_codeSettings;
                    tL_auth_sendCode = tL_auth_sendCode2;
                } else {
                    TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
                    sendchangephonecode.phone_number = h;
                    sendchangephonecode.settings = tL_codeSettings;
                    tL_auth_sendCode = sendchangephonecode;
                }
                TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + pb8.h(this.a.getText().toString(), false) + " " + pb8.h(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    bundle.putString("ephone", "+" + h);
                }
                bundle.putString("phoneFormated", h);
                kz2 kz2Var = this.G;
                if (kz2Var != null) {
                    bundle.putString("country", kz2Var.c);
                }
                this.N = true;
                un3 un3Var = new un3((byte) 15, false);
                un3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                un3Var.b = this.G;
                un3Var.d = (List) this.J.get(this.a.getText().toString());
                i2 = ((e) this.h0).currentAccount;
                this.h0.B1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new tn0(this, bundle, h, un3Var, tL_auth_sendCode3, (byte) 8), 27), true);
                return;
            }
            xk6.E1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        vh2 vh2Var = this.y;
        if (vh2Var != null) {
            vh2Var.c(this.h0.E, false);
        }
        gl.e3(new lk6(this, (byte) 0), xk6.A0);
    }

    @Override
    public final void k(Bundle bundle) {
        String string = bundle.getString("phoneview_code");
        if (string != null) {
            this.a.setText(string);
        }
        String string2 = bundle.getString("phoneview_phone");
        if (string2 != null) {
            this.b.setText(string2);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("phoneview_code", obj);
        }
        String obj2 = this.b.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("phoneview_phone", obj2);
        }
    }

    public final boolean o() {
        xk6 xk6Var = this.h0;
        Activity parentActivity = xk6Var.getParentActivity();
        if (!this.a0 && !this.N && xk6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.l4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((kz2) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        kz2 kz2Var;
        if (!this.U && this.h0.G == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (gl.M1()) {
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xk6 xk6Var = this.h0;
                    if (xk6Var.x && (!z || !z2)) {
                        xk6Var.s.clear();
                        if (!z) {
                            this.h0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.s.isEmpty()) {
                            new c96(this, new ArrayList(this.h0.s), (byte) 23).run();
                            return;
                        }
                        return;
                    }
                    this.U = true;
                    if (!xk6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String h = pb8.h(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(h)) {
                            int i2 = 4;
                            String str = null;
                            if (h.length() > 4) {
                                while (true) {
                                    if (i2 >= 1) {
                                        String substring = h.substring(0, i2);
                                        List list = (List) this.I.get(substring);
                                        if (list == null) {
                                            kz2Var = null;
                                        } else if (list.size() > 1) {
                                            String string = fg7.e1().getString("phone_code_last_matched_" + substring, null);
                                            kz2Var = (kz2) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.H;
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    kz2 kz2Var2 = (kz2) obj;
                                                    if (Objects.equals(kz2Var2.d, string)) {
                                                        kz2Var = kz2Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            kz2Var = (kz2) list.get(0);
                                        }
                                        if (kz2Var != null) {
                                            str = h.substring(i2);
                                            this.a.setText(substring);
                                            z3 = true;
                                            break;
                                        }
                                        i2--;
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                if (!z3) {
                                    str = h.substring(1);
                                    this.a.setText(h.substring(0, 1));
                                }
                            }
                            if (str != null) {
                                this.b.requestFocus();
                                this.b.setText(str);
                                tk6 tk6Var = this.b;
                                tk6Var.setSelection(tk6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            tk6 tk6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(tk6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.O = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.S;
        tk6 tk6Var = this.b;
        if (tk6Var.getText() == null) {
            str = "";
        } else {
            str = tk6Var.getText().toString().replace(" ", "");
        }
        HashMap hashMap = this.J;
        String str3 = null;
        if (hashMap.get(str2) != null && !((List) hashMap.get(str2)).isEmpty()) {
            List list = (List) hashMap.get(str2);
            if (!str.isEmpty()) {
                i = 0;
                while (i < list.size()) {
                    if (str.startsWith(((String) list.get(i)).replace(" ", "").replace("X", "").replace("0", ""))) {
                        break;
                    }
                    i++;
                }
            }
            i = -1;
            if (i == -1) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    String str4 = (String) list.get(i2);
                    if (str4.startsWith("X") || str4.startsWith("0")) {
                        i = i2;
                        break;
                    }
                }
                if (i == -1) {
                    i = 0;
                }
            }
            if (this.T != i) {
                String str5 = (String) ((List) hashMap.get(str2)).get(i);
                int selectionStart = tk6Var.getSelectionStart();
                int selectionEnd = tk6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                tk6Var.setHintText(str3);
                tk6Var.setSelection(Math.max(0, Math.min(tk6Var.length(), selectionStart)), Math.max(0, Math.min(tk6Var.length(), selectionEnd)));
                this.T = i;
            }
        } else if (this.T != -1) {
            int selectionStart2 = tk6Var.getSelectionStart();
            int selectionEnd2 = tk6Var.getSelectionEnd();
            tk6Var.setHintText((String) null);
            tk6Var.setSelection(selectionStart2, selectionEnd2);
            this.T = -1;
        }
    }

    public final void r() {
        String country;
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (ue6.D0().B != null) {
            country = ue6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new qk6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        xk6 xk6Var = this.h0;
        if (xk6Var.G == 0 && !this.V && !this.a0) {
            i = ((e) xk6Var).currentAccount;
            fg7 s1 = fg7.s1(i);
            if (!s1.D3) {
                if (!this.W) {
                    this.W = true;
                    i2 = ((e) xk6Var).currentAccount;
                    or7.f(i2).a(this, or7.I2);
                    i3 = ((e) xk6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.V = true;
            boolean z = r11.j;
            if (z && s1.E3) {
                dl3 dl3Var = new dl3(this, (byte) 25);
                if (!z) {
                    dl3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                yk4 yk4Var = cl4.a;
                if (yk4Var == null) {
                    Object b = ik4.c().b(yk4.class);
                    b.getClass();
                    yk4Var = (yk4) b;
                    cl4.a = yk4Var;
                }
                rad.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                yad yadVar = new yad(wm2.b(0, 1));
                m9d m9dVar = ((rad) yk4Var).a;
                wh0 wh0Var = m9d.l;
                Log.i(wh0Var.b, wh0Var.b("Requesting verification support info.", new Object[0]));
                apb b2 = bpb.b();
                b2.c = new ga4[]{hod.a};
                b2.a = new lyb(yadVar, (byte) 28);
                b2.d = (char) 37303;
                Task e = m9dVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new hc((byte) 0), new zk4(dl3Var)).addOnFailureListener(new hc((byte) 0), new zk4(dl3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        hb7 hb7Var;
        xk6 xk6Var = this.h0;
        if (xk6Var.G == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = r11.i) && !this.f0) {
            if (z || !this.e0) {
                this.f0 = true;
                this.e0 = true;
                final Context context = getContext();
                i = ((e) xk6Var).currentAccount;
                final pk6 pk6Var = new pk6(this, (byte) 0);
                if (!z2) {
                    hb7Var = null;
                } else {
                    context.getClass();
                    final m33 m33Var = new m33(context, (byte) 0);
                    final boolean[] zArr = new boolean[1];
                    TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                    initpasskeylogin.api_id = r11.d;
                    initpasskeylogin.api_hash = r11.e;
                    final Runnable[] runnableArr = {new cu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new hc((byte) 0), new ohc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            z38.b(zArr, pk6Var, z, m33Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    hb7Var = new hb7(zArr, runnableArr, (byte) 2);
                }
                this.g0 = hb7Var;
            }
        }
    }

    public final void u(String str, kz2 kz2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = ue6.E0(kz2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new jz2((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) kz2Var.a);
        setCountryButtonText(yw3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(etb.w0(null, etb.G6, false));
        int w0 = etb.w0(null, etb.D6, false);
        t96 t96Var = this.n;
        t96Var.setTextColor(w0);
        t96Var.setLinkTextColor(etb.w0(null, etb.Xc, false));
        int i = 0;
        while (true) {
            bsb bsbVar = this.d;
            if (i >= bsbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) bsbVar.getChildAt(i);
            textView.setTextColor(etb.w0(null, etb.G6, false));
            textView.setHintTextColor(etb.w0(null, etb.H6, false));
            i++;
        }
        int i2 = etb.H6;
        int w02 = etb.w0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        xk6.m1(imageView, w02, i3, mode);
        this.w = w02;
        int themedColor = this.h0.getThemedColor(etb.i6);
        xk6.n1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = etb.G6;
        this.h.setTextColor(etb.w0(null, i4, false));
        int w03 = etb.w0(null, i4, false);
        tk6 tk6Var = this.a;
        tk6Var.setTextColor(w03);
        int i5 = etb.l6;
        tk6Var.setCursorColor(etb.w0(null, i5, false));
        this.r.setBackgroundColor(etb.w0(null, etb.k6, false));
        int w04 = etb.w0(null, i4, false);
        tk6 tk6Var2 = this.b;
        tk6Var2.setTextColor(w04);
        tk6Var2.setHintTextColor(etb.w0(null, i2, false));
        tk6Var2.setCursorColor(etb.w0(null, i5, false));
        vh2 vh2Var = this.y;
        if (vh2Var != null) {
            int i6 = etb.Y6;
            int i7 = etb.W6;
            int i8 = etb.X6;
            CheckBoxSquare checkBoxSquare = vh2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            vh2Var.g();
        }
        vh2 vh2Var2 = this.E;
        if (vh2Var2 != null) {
            int i9 = etb.Y6;
            int i10 = etb.W6;
            int i11 = etb.X6;
            CheckBoxSquare checkBoxSquare2 = vh2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            vh2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
