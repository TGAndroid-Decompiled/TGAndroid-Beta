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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class wu6 extends h6b implements AdapterView.OnItemSelectedListener, a38 {
    public static final int n0 = 0;
    public final al2 H;
    public byte I;
    public w23 J;
    public final ArrayList K;
    public final HashMap L;
    public final HashMap M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public long T;
    public Toast U;
    public String V;
    public int W;
    public final uu6 a;
    public String a0;
    public final uu6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final lqd d;
    public boolean d0;
    public final wa8 e;
    public boolean e0;
    public final wa8 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public df h0;
    public df i0;
    public boolean j0;
    public boolean k0;
    public hl7 l0;
    public final xu6 m0;
    public final pj6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final al2 y;

    public wu6(xu6 xu6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.m0 = xu6Var;
        this.I = (byte) 0;
        this.K = new ArrayList();
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = 0;
        this.T = 0L;
        this.W = -1;
        this.j0 = false;
        this.k0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        sw2.t(textView, 1, 18.0f);
        if (xu6Var.J == 2) {
            i = 2131752481;
        } else {
            i = 2131742152;
        }
        textView.setText(qo6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView, tzg.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new j46(this, context, (byte) 13));
        pj6 pj6Var = new pj6(context, null);
        this.n = pj6Var;
        if (xu6Var.J == 2) {
            i2 = 2131752482;
        } else {
            i2 = 2131744360;
        }
        pj6Var.setText(qo6.M0(i2, null));
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(17);
        pj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        addView(pj6Var, tzg.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new uq3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(tz3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232204);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, tzg.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, tzg.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        wa8 wa8Var = new wa8(context, null);
        this.e = wa8Var;
        wa8Var.setText(qo6.M0(2131751677, null));
        wa8Var.addView(linearLayout, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        wa8Var.setForceUseCenter(true);
        wa8Var.setFocusable(true);
        wa8Var.setContentDescription(qo6.M0(2131751677, null));
        wa8Var.setOnFocusChangeListener(new lv0(this, (byte) 13));
        addView(wa8Var, tzg.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        wa8Var.setOnClickListener(new View.OnClickListener(this) {
            public final wu6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x51 x51Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                wu6 wu6Var = this.b;
                switch (b) {
                    case 0:
                        xu6 xu6Var2 = wu6Var.m0;
                        if (xu6Var2.getParentActivity() != null) {
                            boolean z = !xu6Var2.H;
                            xu6Var2.H = z;
                            ((al2) view).c(z, true);
                            boolean z2 = xu6Var2.H;
                            af6 af6Var = xu6Var2.d0;
                            if (z2) {
                                x51Var = new x51(af6Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743739;
                                i6 = 2131623992;
                            } else {
                                x51Var = new x51(af6Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743740;
                                i6 = 2131623991;
                            }
                            sw2.v(str, i5, x51Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        xu6 xu6Var3 = wu6Var.m0;
                        if (xu6Var3.getParentActivity() != null) {
                            boolean z3 = !xu6Var3.I;
                            xu6Var3.I = z3;
                            ((al2) view).c(z3, true);
                            if (xu6Var3.getConnectionsManager().isTestBackend() != xu6Var3.I) {
                                xu6Var3.getConnectionsManager().switchBackend(false);
                                kq7 messagesController = xu6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ok7(messagesController, (byte) 24), 10);
                            }
                            wu6Var.r();
                            return;
                        }
                        return;
                    default:
                        a33 a33Var = new a33(wu6Var.K, true);
                        a33Var.r = new su6(wu6Var);
                        wu6Var.m0.presentFragment(a33Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        wa8 wa8Var2 = new wa8(context, null);
        this.f = wa8Var2;
        wa8Var2.addView(linearLayout2, tzg.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        wa8Var2.setText(qo6.M0(2131746855, null));
        addView(wa8Var2, tzg.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, tzg.o(-2, -2));
        uu6 uu6Var = new uu6(this, context, (byte) 0);
        this.a = uu6Var;
        uu6Var.setInputType(3);
        uu6Var.setCursorSize(an.M(20.0f));
        uu6Var.setCursorWidth(1.5f);
        uu6Var.setPadding(an.M(10.0f), 0, 0, 0);
        uu6Var.setTextSize(1, 16.0f);
        uu6Var.setMaxLines(1);
        uu6Var.setGravity(19);
        uu6Var.setImeOptions(268435461);
        uu6Var.setBackground(null);
        uu6Var.setShowSoftInputOnFocus(an.E1());
        uu6Var.setContentDescription(qo6.M0(2131748379, null));
        linearLayout2.addView(uu6Var, tzg.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        uu6Var.addTextChangedListener(new is6(this, (byte) 3));
        uu6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final wu6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                wu6 wu6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        mu6 mu6Var = wu6Var.m0.f0;
                        if (mu6Var != null) {
                            mu6Var.h.callOnClick();
                        } else {
                            wu6Var.h(null);
                        }
                        return true;
                    default:
                        uu6 uu6Var2 = wu6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        uu6Var2.requestFocus();
                        uu6Var2.setSelection(uu6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = tzg.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, an.M(0.5f));
        linearLayout2.addView(view, k);
        uu6 uu6Var2 = new uu6(this, context, (byte) 1);
        this.b = uu6Var2;
        uu6Var2.setInputType(3);
        uu6Var2.setPadding(0, 0, 0, 0);
        uu6Var2.setCursorSize(an.M(20.0f));
        uu6Var2.setCursorWidth(1.5f);
        uu6Var2.setTextSize(1, 16.0f);
        uu6Var2.setMaxLines(1);
        uu6Var2.setGravity(19);
        uu6Var2.setImeOptions(268435461);
        uu6Var2.setBackground(null);
        uu6Var2.setShowSoftInputOnFocus(an.E1());
        uu6Var2.setContentDescription(qo6.M0(2131746855, null));
        linearLayout2.addView(uu6Var2, tzg.c(36.0f, -1));
        uu6Var2.addTextChangedListener(new io2(this, (byte) 1));
        uu6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final wu6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                wu6 wu6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        mu6 mu6Var = wu6Var.m0.f0;
                        if (mu6Var != null) {
                            mu6Var.h.callOnClick();
                        } else {
                            wu6Var.h(null);
                        }
                        return true;
                    default:
                        uu6 uu6Var22 = wu6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        uu6Var22.requestFocus();
                        uu6Var22.setSelection(uu6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (xu6Var.y && xu6Var.J == 0) {
            al2 al2Var = new al2(context, 2);
            this.y = al2Var;
            al2Var.e(qo6.M0(2131743747, "SyncContacts"), "", xu6Var.H, false, false);
            if (qo6.a0 && an.Q1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(al2Var, tzg.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            al2Var.setOnClickListener(new View.OnClickListener(this) {
                public final wu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    x51 x51Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    wu6 wu6Var = this.b;
                    switch (b) {
                        case 0:
                            xu6 xu6Var2 = wu6Var.m0;
                            if (xu6Var2.getParentActivity() != null) {
                                boolean z = !xu6Var2.H;
                                xu6Var2.H = z;
                                ((al2) view2).c(z, true);
                                boolean z2 = xu6Var2.H;
                                af6 af6Var = xu6Var2.d0;
                                if (z2) {
                                    x51Var = new x51(af6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743739;
                                    i6 = 2131623992;
                                } else {
                                    x51Var = new x51(af6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743740;
                                    i6 = 2131623991;
                                }
                                sw2.v(str, i52, x51Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            xu6 xu6Var3 = wu6Var.m0;
                            if (xu6Var3.getParentActivity() != null) {
                                boolean z3 = !xu6Var3.I;
                                xu6Var3.I = z3;
                                ((al2) view2).c(z3, true);
                                if (xu6Var3.getConnectionsManager().isTestBackend() != xu6Var3.I) {
                                    xu6Var3.getConnectionsManager().switchBackend(false);
                                    kq7 messagesController = xu6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ok7(messagesController, (byte) 24), 10);
                                }
                                wu6Var.r();
                                return;
                            }
                            return;
                        default:
                            a33 a33Var = new a33(wu6Var.K, true);
                            a33Var.r = new su6(wu6Var);
                            wu6Var.m0.presentFragment(a33Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = a41.a;
        if (xu6Var.J == 0) {
            al2 al2Var2 = new al2(context, 2);
            this.H = al2Var2;
            String M0 = qo6.M0(2131751529, null);
            boolean isTestBackend = xu6Var.getConnectionsManager().isTestBackend();
            xu6Var.I = isTestBackend;
            al2Var2.e(M0, "", isTestBackend, false, false);
            addView(al2Var2, tzg.t(-2, -1, 51, 16, 0, 16 + ((qo6.a0 && an.Q1()) ? i5 : 0), 0));
            i3 -= 24;
            al2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final wu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    x51 x51Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    wu6 wu6Var = this.b;
                    switch (b) {
                        case 0:
                            xu6 xu6Var2 = wu6Var.m0;
                            if (xu6Var2.getParentActivity() != null) {
                                boolean z2 = !xu6Var2.H;
                                xu6Var2.H = z2;
                                ((al2) view2).c(z2, true);
                                boolean z22 = xu6Var2.H;
                                af6 af6Var = xu6Var2.d0;
                                if (z22) {
                                    x51Var = new x51(af6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743739;
                                    i6 = 2131623992;
                                } else {
                                    x51Var = new x51(af6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743740;
                                    i6 = 2131623991;
                                }
                                sw2.v(str, i52, x51Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            xu6 xu6Var3 = wu6Var.m0;
                            if (xu6Var3.getParentActivity() != null) {
                                boolean z3 = !xu6Var3.I;
                                xu6Var3.I = z3;
                                ((al2) view2).c(z3, true);
                                if (xu6Var3.getConnectionsManager().isTestBackend() != xu6Var3.I) {
                                    xu6Var3.getConnectionsManager().switchBackend(false);
                                    kq7 messagesController = xu6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ok7(messagesController, (byte) 24), 10);
                                }
                                wu6Var.r();
                                return;
                            }
                            return;
                        default:
                            a33 a33Var = new a33(wu6Var.K, true);
                            a33Var.r = new su6(wu6Var);
                            wu6Var.m0.presentFragment(a33Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !an.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(an.M(i3));
            addView(space, tzg.o(-2, -2));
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
                    String i0 = qo6.i0(2131750439, obj.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(obj.d, i0)) {
                        obj.b = obj.a;
                        obj.a = i0;
                    }
                }
                this.K.add(0, obj);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(obj);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        Collections.sort(this.K, Comparator$CC.comparing(new k20((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        ConnectionsManager.getInstance(xu6Var.getAccountInstance().a).sendRequest(new asc((byte) 18), new l34(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            uu6 uu6Var3 = this.b;
            uu6Var3.setSelection(uu6Var3.length());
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
        loadAnimation.setInterpolator(tz3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        lqd lqdVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        lqdVar.a(charSequence, z, false);
        wa8 wa8Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wa8Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void d() {
        this.Q = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == e38.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = e38.K2;
        if (i == i5) {
            xu6 xu6Var = this.m0;
            i3 = ((e) xu6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) xu6Var).currentAccount;
                e38.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        int i;
        hl7 hl7Var = this.l0;
        if (hl7Var != null) {
            hl7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            e38.f(i).n(this, e38.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        df dfVar = this.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            this.h0 = null;
        }
        df dfVar2 = this.i0;
        if (dfVar2 != null) {
            dfVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return qo6.M0(2131742142, "YourPhone");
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
        int i2;
        TL_account.inputSimStatus inputsimstatus;
        TLMethod<?> tLMethod;
        int i3;
        boolean z8;
        if (this.m0.getParentActivity() != null && !this.Q && !this.m0.x0) {
            boolean z9 = a41.a;
            mk4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.R) {
                    Point point = an.q;
                    if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > an.M(20.0f)) {
                        xu6 xu6Var = this.m0;
                        xu6Var.X = new nu6(this, (byte) 1);
                        an.x1(xu6Var.fragmentView);
                        return;
                    }
                    xu6 xu6Var2 = this.m0;
                    Context context = this.m0.fragmentView.getContext();
                    xu6 xu6Var3 = this.m0;
                    xu6Var2.f0 = new mu6(context, (ViewGroup) xu6Var3.fragmentView, xu6Var3.R, str2, new bl3(this, (byte) 17));
                    mu6 mu6Var = this.m0.f0;
                    mu6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new lu6(mu6Var, (byte) 0));
                    duration.addUpdateListener(new iu6(mu6Var, (byte) 1));
                    duration.setInterpolator(d93.f);
                    duration.start();
                    return;
                }
                this.R = false;
                mu6 mu6Var2 = this.m0.f0;
                if (mu6Var2 != null) {
                    int i4 = mu6.J;
                    mu6Var2.a();
                }
                boolean P1 = an.P1();
                if (P1) {
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 28 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i5 >= 26 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (this.m0.w) {
                        z = P1;
                        if (!"888".equals(this.a.getText().toString())) {
                            this.m0.r.clear();
                            if (!z3) {
                                this.m0.r.add("android.permission.READ_PHONE_STATE");
                            }
                            if (!z4) {
                                this.m0.r.add("android.permission.CALL_PHONE");
                            }
                            if (!z5) {
                                this.m0.r.add("android.permission.READ_CALL_LOG");
                            }
                            if (!z8 && i5 >= 26) {
                                this.m0.r.add("android.permission.READ_PHONE_NUMBERS");
                            }
                            if (!this.m0.r.isEmpty()) {
                                SharedPreferences g1 = kq7.g1();
                                if (!g1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                    try {
                                        this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                        return;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                g1.edit().putBoolean("firstlogin", false).commit();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                                alertDialog$Builder.j(qo6.M0(2131751694, "Continue"), null);
                                int i6 = 2131623958;
                                if (!z3 && (!z4 || !z5)) {
                                    alertDialog$Builder.a.X = qo6.M0(2131754227, "AllowReadCallAndLog");
                                } else if (z4 && z5) {
                                    alertDialog$Builder.a.X = qo6.M0(2131754228, "AllowReadCall");
                                    i6 = 2131624083;
                                } else {
                                    alertDialog$Builder.a.X = qo6.M0(2131754226, "AllowReadCallLog");
                                }
                                int i7 = ord.F5;
                                alertDialog$Builder.l(i6, 46, ord.v0(null, i7, false), null);
                                alertDialog$Builder.m(i7, null);
                                xu6 xu6Var4 = this.m0;
                                xu6Var4.h = xu6Var4.showDialog(alertDialog$Builder.a);
                                this.R = true;
                                return;
                            }
                        }
                    } else {
                        z = P1;
                    }
                    z2 = true;
                } else {
                    z = P1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.I == z2) {
                    this.m0.P1(qo6.M0(2131745632, null), qo6.M0(2131752057, "ChooseCountry"));
                    this.m0.O1(false, z2);
                    return;
                }
                String str3 = "";
                String i8 = wn8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                xu6 xu6Var5 = this.m0;
                if (xu6Var5.J == 0 && (xu6Var5.getParentActivity() instanceof LaunchActivity)) {
                    for (int i9 = 0; i9 < 4; i9++) {
                        mfe h = mfe.h(i9);
                        if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                            xu6 xu6Var6 = this.m0;
                            if (isTestBackend == xu6Var6.I) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xu6Var6.getParentActivity());
                                alertDialog$Builder2.a.V = qo6.M0(2131689472, null);
                                alertDialog$Builder2.a.X = qo6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(qo6.M0(2131754689, "AccountSwitch"), new qi(this, i9, (byte) 13));
                                alertDialog$Builder2.g(qo6.M0(2131747396, "OK"), null);
                                this.m0.showDialog(alertDialog$Builder2.a);
                                this.m0.O1(false, true);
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
                if (this.m0.r0 || TextUtils.isEmpty(a41.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = i70.b();
                if (b != null) {
                    for (int i10 = 0; i10 < b.size(); i10++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = a41.a;
                            mk4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i11 = sharedPreferences.getInt("count", 0);
                if (i11 != 0) {
                    arrayList = new ArrayList();
                    int i12 = 0;
                    while (i12 < i11) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i12, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i12++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i13)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i14 = 0; i14 < Math.min(20, arrayList.size()); i14++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i14));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i15, Utilities.f(serializedData2.toByteArray()));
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
                        HashSet G1 = this.m0.G1();
                        if (!G1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(G1).anyMatch(new gc6(i8, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (mfe.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        mk4.g(e2, true);
                    }
                }
                xu6 xu6Var7 = this.m0;
                if (xu6Var7.J != 2) {
                    i = ((e) xu6Var7).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.api_hash = a41.e;
                    tLMethod2.api_id = a41.d;
                    tLMethod2.phone_number = i8;
                    i2 = ((e) this.m0).currentAccount;
                    c4b n = c4b.n(i2);
                    if (i8.equals(this.a0) || n.q(i8)) {
                        int i16 = -1;
                        g4b d = h4b.d(-1, a.b, i8);
                        if (!d.b && (inputsimstatus = d.a) != null) {
                            inputsimstatus.fresh = true;
                        } else {
                            Context context2 = a.b;
                            TL_account.inputSimStatus inputsimstatus2 = new TL_account.inputSimStatus();
                            inputsimstatus2.status = w8c.simMatchStatusUnsupported;
                            inputsimstatus2.env = h4b.e(context2);
                            inputsimstatus2.active_subscription_count = 0;
                            inputsimstatus2.flags |= 16;
                            inputsimstatus = inputsimstatus2;
                        }
                        inputsimstatus.trigger = "login";
                        inputsimstatus.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        n.N = inputsimstatus.seq;
                        TL_account.inputSimStatus inputsimstatus3 = d.a;
                        if (inputsimstatus3 != null && (inputsimstatus3.flags & 2) != 0) {
                            i16 = inputsimstatus3.matched_subscription_id;
                        }
                        n.O = i16;
                        n.P = i8;
                        n.v("login snapshot: ".concat(c4b.f(inputsimstatus)));
                        tL_codeSettings.sim_status = inputsimstatus;
                    }
                    tLMethod2.settings = tL_codeSettings;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.phone_number = i8;
                    tLMethod3.settings = tL_codeSettings;
                    tLMethod = tLMethod3;
                }
                TLMethod<?> tLMethod4 = tLMethod;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + wn8.i(this.a.getText().toString(), false) + " " + wn8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    bundle.putString("ephone", "+" + i8);
                }
                bundle.putString("phoneFormated", i8);
                w23 w23Var = this.J;
                if (w23Var != null) {
                    bundle.putString("country", w23Var.c);
                }
                this.Q = true;
                t63 t63Var = new t63((byte) 20, false);
                t63Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                t63Var.b = this.J;
                t63Var.c = (List) this.M.get(this.a.getText().toString());
                i3 = ((e) this.m0).currentAccount;
                this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod4, new hq0(this, bundle, i8, t63Var, tL_codeSettings, tLMethod4, (byte) 2), 27), true);
                return;
            }
            xu6.U1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        al2 al2Var = this.y;
        if (al2Var != null) {
            al2Var.c(this.m0.H, false);
        }
        an.i3(new nu6(this, (byte) 0), xu6.G0);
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
        xu6 xu6Var = this.m0;
        Activity parentActivity = xu6Var.getParentActivity();
        if (!this.f0 && !this.Q && xu6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((w23) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        w23 w23Var;
        if (!this.c0 && this.m0.J == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (an.P1()) {
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xu6 xu6Var = this.m0;
                    if (xu6Var.x && (!z || !z2)) {
                        xu6Var.s.clear();
                        if (!z) {
                            this.m0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.m0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.s.isEmpty()) {
                            this.m0.h0 = true;
                            new dt6(this, new ArrayList(this.m0.s), (byte) 7).run();
                            return;
                        }
                        return;
                    }
                    this.c0 = true;
                    if (!xu6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = wn8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.L.get(substring);
                                        if (list == null) {
                                            w23Var = null;
                                        } else if (list.size() > 1) {
                                            String string = kq7.g1().getString("phone_code_last_matched_" + substring, null);
                                            w23Var = (w23) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.K;
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i4);
                                                    i4++;
                                                    w23 w23Var2 = (w23) obj;
                                                    if (Objects.equals(w23Var2.d, string)) {
                                                        w23Var = w23Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            w23Var = (w23) list.get(0);
                                        }
                                        if (w23Var != null) {
                                            str = i2.substring(i3);
                                            this.a.setText(substring);
                                            z3 = true;
                                            break;
                                        }
                                        i3--;
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                if (!z3) {
                                    str = i2.substring(1);
                                    this.a.setText(i2.substring(0, 1));
                                }
                            }
                            if (str != null) {
                                this.b.requestFocus();
                                this.b.setText(str);
                                uu6 uu6Var = this.b;
                                uu6Var.setSelection(uu6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            uu6 uu6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(uu6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.R = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.V;
        uu6 uu6Var = this.b;
        if (uu6Var.getText() == null) {
            str = "";
        } else {
            str = uu6Var.getText().toString().replace(" ", "");
        }
        HashMap hashMap = this.M;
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
            if (this.W != i) {
                String str5 = (String) ((List) hashMap.get(str2)).get(i);
                int selectionStart = uu6Var.getSelectionStart();
                int selectionEnd = uu6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                uu6Var.setHintText(str3);
                uu6Var.setSelection(Math.max(0, Math.min(uu6Var.length(), selectionStart)), Math.max(0, Math.min(uu6Var.length(), selectionEnd)));
                this.W = i;
            }
        } else if (this.W != -1) {
            int selectionStart2 = uu6Var.getSelectionStart();
            int selectionEnd2 = uu6Var.getSelectionEnd();
            uu6Var.setHintText((String) null);
            uu6Var.setSelection(selectionStart2, selectionEnd2);
            this.W = -1;
        }
    }

    public final void r() {
        String country;
        ?? tLMethod = new TLMethod();
        if (qo6.D0().B != null) {
            country = qo6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        this.m0.getConnectionsManager().sendRequest(tLMethod, new ru6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        xu6 xu6Var = this.m0;
        if (xu6Var.J == 0 && !this.d0 && !this.f0 && !xu6Var.h0) {
            i = ((e) xu6Var).currentAccount;
            kq7 w1 = kq7.w1(i);
            if (!w1.I3) {
                if (!this.e0) {
                    this.e0 = true;
                    i2 = ((e) xu6Var).currentAccount;
                    e38.f(i2).a(this, e38.K2);
                    i3 = ((e) xu6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.d0 = true;
            boolean z = a41.j;
            if (z && w1.J3) {
                eq3 eq3Var = new eq3(this, (byte) 27);
                if (!z) {
                    eq3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                or4 or4Var = sr4.a;
                if (or4Var == null) {
                    Object b = yq4.c().b(or4.class);
                    b.getClass();
                    or4Var = (or4) b;
                    sr4.a = or4Var;
                }
                hcf.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                ocf ocfVar = new ocf(cq2.b(0, 1));
                cbf cbfVar = ((hcf) or4Var).a;
                ek0 ek0Var = cbf.l;
                Log.i(ek0Var.b, ek0Var.b("Requesting verification support info.", new Object[0]));
                knd b2 = lnd.b();
                b2.c = new ig4[]{zpf.a};
                b2.a = new xxe(ocfVar, (byte) 13);
                b2.d = (char) 37303;
                Task e = cbfVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new oc((byte) 0), new pr4(eq3Var)).addOnFailureListener(new oc((byte) 0), new pr4(eq3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        hl7 hl7Var;
        xu6 xu6Var = this.m0;
        if (xu6Var.J == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = a41.i) && !this.k0) {
            if (z || !this.j0) {
                this.k0 = true;
                this.j0 = true;
                final Context context = getContext();
                i = ((e) xu6Var).currentAccount;
                final qu6 qu6Var = new qu6(this, (byte) 0);
                if (!z2) {
                    hl7Var = null;
                } else {
                    context.getClass();
                    final om0 om0Var = new om0(context, (byte) 1);
                    final boolean[] zArr = new boolean[1];
                    ?? tLMethod = new TLMethod();
                    tLMethod.api_id = a41.d;
                    tLMethod.api_hash = a41.e;
                    final Runnable[] runnableArr = {new vx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            fg8.b(zArr, qu6Var, z, om0Var, context, i, runnableArr, (jic) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    hl7Var = new hl7(zArr, runnableArr, (byte) 2);
                }
                this.l0 = hl7Var;
            }
        }
    }

    public final void u(String str, w23 w23Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = qo6.E0(w23Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new v23((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) w23Var.a);
        setCountryButtonText(p24.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(ord.v0(null, ord.A6, false));
        int v0 = ord.v0(null, ord.x6, false);
        pj6 pj6Var = this.n;
        pj6Var.setTextColor(v0);
        pj6Var.setLinkTextColor(ord.v0(null, ord.Rc, false));
        int i = 0;
        while (true) {
            lqd lqdVar = this.d;
            if (i >= lqdVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) lqdVar.getChildAt(i);
            textView.setTextColor(ord.v0(null, ord.A6, false));
            textView.setHintTextColor(ord.v0(null, ord.B6, false));
            i++;
        }
        int i2 = ord.B6;
        int v02 = ord.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        xu6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(ord.c6);
        xu6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = ord.A6;
        this.h.setTextColor(ord.v0(null, i4, false));
        int v03 = ord.v0(null, i4, false);
        uu6 uu6Var = this.a;
        uu6Var.setTextColor(v03);
        int i5 = ord.f6;
        uu6Var.setCursorColor(ord.v0(null, i5, false));
        this.r.setBackgroundColor(ord.v0(null, ord.e6, false));
        int v04 = ord.v0(null, i4, false);
        uu6 uu6Var2 = this.b;
        uu6Var2.setTextColor(v04);
        uu6Var2.setHintTextColor(ord.v0(null, i2, false));
        uu6Var2.setCursorColor(ord.v0(null, i5, false));
        al2 al2Var = this.y;
        if (al2Var != null) {
            int i6 = ord.S6;
            int i7 = ord.Q6;
            int i8 = ord.R6;
            CheckBoxSquare checkBoxSquare = al2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            al2Var.g();
        }
        al2 al2Var2 = this.H;
        if (al2Var2 != null) {
            int i9 = ord.S6;
            int i10 = ord.Q6;
            int i11 = ord.R6;
            CheckBoxSquare checkBoxSquare2 = al2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            al2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
