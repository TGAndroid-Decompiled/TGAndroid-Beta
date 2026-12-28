package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ysa extends e implements uv7 {
    public sa9 a;
    public TextView b;
    public TextView c;
    public v61 d;
    public v61 e;
    public v61 f;
    public boolean h;

    public static v61 h0(LinearLayout linearLayout, String str, Runnable runnable) {
        v61 v61Var = new v61(null, linearLayout.getContext(), false);
        v61Var.setRoundRadius(24);
        v61Var.i(str, false, true);
        v61Var.setOnClickListener(new jo3(runnable, (byte) 9));
        linearLayout.addView(v61Var, nqh.o(-1, 48));
        return v61Var;
    }

    public static Dialog k0(e eVar) {
        String str;
        if (eVar.getParentActivity() == null) {
            return null;
        }
        eta n = eta.n(eVar.getCurrentAccount());
        qzc f = b6f.h(eVar.getCurrentAccount()).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = emb.l(new StringBuilder("+"), f.phone, sf8.g());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        alertDialog$Builder.a.V = ki6.M0(2131744870, null);
        alertDialog$Builder.a.X = nm.X2(ki6.a0(null, null, 2131744871, str));
        alertDialog$Builder.j(ki6.M0(2131744852, null), new h6(eVar, (byte) 6));
        alertDialog$Builder.g(ki6.M0(2131744872, null), null);
        Dialog showDialog = eVar.showDialog(alertDialog$Builder.a);
        if (showDialog != null) {
            Utilities.d.b(new zsa(n, (byte) 12));
        }
        return showDialog;
    }

    public static void m0(e eVar, Runnable runnable) {
        s7c s7cVar;
        int i;
        eta n = eta.n(eVar.getCurrentAccount());
        if (n.getMessagesController().r4.C.f && t4.j(a.b)) {
            e51 m = t4.m(n.d, a.b, n.a());
            if (!m.b && (s7cVar = (s7c) m.c) != null && s7cVar.status == apc.simMatchStatusMatched && !s7cVar.ambiguous) {
                if (s7cVar != null && (s7cVar.flags & 2) != 0) {
                    i = s7cVar.matched_subscription_id;
                } else {
                    i = -1;
                }
                if (i > 0) {
                    n.getConnectionsManager().sendRequest(new hkd((byte) 13), new ata(n, new mo9(new jl9(runnable, eVar, (byte) 13), (byte) 9), (byte) 0), 2);
                    return;
                }
            }
        }
        n0(eVar, runnable, false);
    }

    public static void n0(final e eVar, final Runnable runnable, final boolean z) {
        final int currentAccount = eVar.getCurrentAccount();
        final qzc f = b6f.h(currentAccount).f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            final ?? tLMethod = new TLMethod();
            lxb lxbVar = new lxb();
            tLMethod.settings = lxbVar;
            lxbVar.allow_app_hash = b.b.hasServices();
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            if (tLMethod.settings.allow_app_hash) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                boolean z2 = y21.a;
                a.t();
                edit.putString("sms_hash", "O2P2z+/jBpJ").apply();
            } else {
                sharedPreferences.edit().remove("sms_hash").apply();
            }
            SmsReceiver.a = -1;
            SmsReceiver.d = false;
            final Bundle bundle = new Bundle();
            bundle.putString("phone", "+" + f.phone);
            bundle.putString("phoneFormated", f.phone);
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    nm.h3(new el7(runnable, tLObject, f, bundle, eVar, z, tL_error, currentAccount, tLMethod));
                }
            }, 2);
            return;
        }
        runnable.run();
    }

    public static void p0(e eVar) {
        eta n = eta.n(eVar.getCurrentAccount());
        if (!n.r()) {
            m0(eVar, new sd((byte) 10));
            return;
        }
        Utilities.d.b(new mda(n, new d45(eVar, (byte) 2), (byte) 17));
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        org.telegram.ui.ActionBar.a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        createActionBar.setCastShadows(false);
        return createActionBar;
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(aje.v0(null, aje.X5, false));
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        frameLayout.addView(scrollView, nqh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(32.0f), nm.M(32.0f) + nm.m, nm.M(32.0f), nm.M(16.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout.addView(linearLayout2, nqh.l(1.0f, -1, -2));
        LinearLayout j = g59.j(context, 1);
        linearLayout.addView(j, nqh.k(0.0f, 24.0f, 0.0f, 0.0f, -1, -2));
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAutoRepeat(true);
        this.a.f(2131624330, 160, 160, null);
        this.a.d();
        linearLayout2.addView(this.a, nqh.t(160, 160, 1, 0, 0, 0, 20));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(aje.v0(null, aje.A6, false));
        this.b.setTextSize(1, 22.0f);
        this.b.setTypeface(nm.o());
        this.b.setGravity(17);
        TextView l = g59.l(linearLayout2, this.b, nqh.t(-2, -2, 1, 0, 0, 0, 12), context);
        this.c = l;
        l.setTextColor(aje.v0(null, aje.x6, false));
        this.c.setTextSize(1, 15.0f);
        this.c.setGravity(17);
        this.c.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout2.addView(this.c, nqh.t(-2, -2, 1, 0, 0, 0, 28));
        v61 h = emb.h(24, null, context, true);
        this.d = h;
        h.i(ki6.M0(2131744852, null), false, true);
        this.d.setOnClickListener(new dja(this, (byte) 5));
        linearLayout2.addView(this.d, nqh.o(-1, 48));
        this.e = h0(j, ki6.M0(2131744873, null), new xsa(this, (byte) 0));
        h0(j, ki6.M0(2131751378, null), new xsa(this, (byte) 1));
        this.f = h0(j, ki6.M0(2131744855, null), new xsa(this, (byte) 2));
        h0(j, ki6.M0(2131748382, null), new xsa(this, (byte) 3)).setTextColor(aje.v0(null, aje.j7, false));
        this.fragmentView = frameLayout;
        o0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.h3) {
            o0();
        }
    }

    public final void i0() {
        if (this.h) {
            return;
        }
        eta n = eta.n(this.currentAccount);
        if (!n.r()) {
            l0();
            return;
        }
        this.h = true;
        this.d.setLoading(true);
        Utilities.d.b(new mda(n, new mo9(this, (byte) 8), (byte) 17));
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final ArrayList j0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            if (i != this.currentAccount && b6f.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public final void l0() {
        qzc f;
        if (!this.h && getParentActivity() != null && (f = getUserConfig().f()) != null && !TextUtils.isEmpty(f.phone)) {
            this.h = true;
            this.d.setLoading(true);
            m0(this, new xsa(this, (byte) 4));
        }
    }

    public final void o0() {
        boolean z;
        String str;
        int i;
        if (this.fragmentView == null) {
            return;
        }
        eta n = eta.n(this.currentAccount);
        int i2 = 0;
        if (u4.q(a.b).b == 1) {
            z = true;
        } else {
            z = false;
        }
        qzc f = getUserConfig().f();
        if (f != null && !TextUtils.isEmpty(f.phone)) {
            str = emb.l(new StringBuilder("+"), f.phone, sf8.g());
        } else {
            str = "";
        }
        boolean s = n.s();
        TextView textView = this.b;
        if (s) {
            textView.setText(ki6.M0(2131744862, null));
            g59.q(null, null, 2131744863, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            v61 v61Var = this.e;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            v61Var.setVisibility(i);
        } else if (z) {
            textView.setText(ki6.M0(2131744853, null));
            g59.q(null, null, 2131744854, new Object[]{str}, this.c);
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            textView.setText(ki6.M0(2131744853, null));
            g59.q(null, null, 2131744869, new Object[]{str}, this.c);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
        }
        v61 v61Var2 = this.f;
        if (j0().isEmpty()) {
            i2 = 8;
        }
        v61Var2.setVisibility(i2);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, yv7.h3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.h3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        super.onResume();
        o0();
        Utilities.d.b(new zsa(eta.n(this.currentAccount), (byte) 12));
    }
}
