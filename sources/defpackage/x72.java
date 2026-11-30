package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;
public final class x72 implements cj9, ph7, fd, zac, l8, gq8, dr2, OnFailureListener, f4a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, ga9, ia6, ha6, s84, ha9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public x72(uj ujVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = ujVar;
        this.c = obj;
    }

    @Override
    public final void a(Object obj, ml4 ml4Var) {
        ((vj) obj).k((d74) this.c, new vz6(ml4Var, ((qa3) this.b).e));
    }

    @Override
    public final p84[] b(Uri uri, Map map) {
        p84 uc3Var;
        vc3 vc3Var = (vc3) this.b;
        np4 np4Var = (np4) this.c;
        if (vc3Var.c.j(np4Var)) {
            uc3Var = new kib(vc3Var.c.r(np4Var), null);
        } else {
            uc3Var = new uc3(np4Var);
        }
        return new p84[]{uc3Var};
    }

    @Override
    public final Object b0(km2 km2Var) {
        String str = (String) this.b;
        pq2 pq2Var = (pq2) this.c;
        try {
            Trace.beginSection(str);
            return pq2Var.f.b0(km2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void c() {
        be2 be2Var = (be2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (be2Var.c != null) {
            be2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            be2Var.a();
        }
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final boolean d(int i, View view) {
        hm hmVar;
        xy3 xy3Var = (xy3) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof qy3) || (hmVar = ((qy3) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(xy3Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(hl.M(26.0f), 0, hl.M(26.0f), 0);
        a8Var.setText(xd6.M0(2131751724, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(hl.o());
        a8Var.setOnClickListener(new ve3(xy3Var, hmVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = xy3Var.getContext().getDrawable(2131232583).mutate();
        vsb.x(linearLayout, mutate, xrb.G8, xy3Var.J0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        xy3Var.A1 = m8Var;
        m8Var.setClippingEnabled(true);
        xy3Var.A1.g();
        xy3Var.A1.setInputMethodMode(2);
        xy3Var.A1.setSoftInputMode(0);
        xy3Var.A1.setOutsideTouchable(true);
        xy3Var.A1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        xy3Var.A1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - hl.M(49.0f)), iArr[1] - hl.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final jw5 e(tj9 tj9Var) {
        trb trbVar = (trb) this.c;
        c82 c82Var = (c82) ((uh2) this.b).c;
        jw5 jw5Var = new jw5(c82Var, trbVar, tj9Var, false, false, true);
        c82Var.I = jw5Var;
        return jw5Var;
    }

    @Override
    public final void f(wn4 wn4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                hl.d3(new qn1(spannableString, wn4Var, (ff2) obj, (byte) 25));
                return;
            default:
                hl.d3(new qn1(spannableString, wn4Var, (jp2) obj, (byte) 26));
                return;
        }
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((zd2) this.b).e0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).q0((Context) obj, view, i, f);
                return;
            default:
                ((gk3) obj2).N3((fk3) obj, view, i);
                return;
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        uj ujVar = (uj) this.b;
        switch (b) {
            case 20:
                ((vj) obj).w(ujVar, (pv6) this.c);
                return;
            default:
                ((vj) obj).onRenderedFirstFrame(ujVar);
                return;
        }
    }

    @Override
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        qw4 nw4Var;
        String str2;
        g13 f13Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                z23 z23Var = (z23) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof ao) && b33.b.contains(Integer.valueOf(((ao) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            nw4Var = new qp7(str3);
                        }
                        nw4Var = new pw4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            nw4Var = new rw4(str3);
                        }
                        nw4Var = new pw4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        nw4Var = new nw4(str3);
                    }
                    nw4Var = new pw4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a(cancellationSignal)) {
                    z23Var.f().execute(new y23(z23Var, nw4Var, (byte) 0));
                    return;
                }
                return;
            default:
                g33 g33Var = (g33) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof ao) && b33.b.contains(Integer.valueOf(((ao) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    f13Var = new e13(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    f13Var = new i13(str4);
                } else {
                    f13Var = new f13(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a(cancellationSignal2)) {
                    Executor executor = g33Var.g;
                    if (executor != null) {
                        executor.execute(new f33(g33Var, f13Var, (byte) 0));
                        return;
                    } else {
                        xt5.e("executor");
                        throw null;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void run(long j) {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                n92 n92Var = (n92) obj2;
                n92Var.getClass();
                ((id) obj).dismiss();
                n92Var.O0 = false;
                if (j != 0) {
                    n92Var.w0 = j;
                    TLRPC.Chat M0 = n92Var.getMessagesController().M0(Long.valueOf(j));
                    n92Var.x0 = M0;
                    TLRPC.ChatFull chatFull = n92Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != n92Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != n92Var.I0) {
                        z2 = true;
                    }
                    n92Var.getMessagesController().o5(n92Var.w0, n92Var.F0, n92Var.H0, n92Var.I0);
                    TLRPC.Chat chat = n92Var.x0;
                    chat.forum = n92Var.F0;
                    chat.forum_tabs = n92Var.H0;
                    chat.forum_sidebar = n92Var.I0;
                    if (z || z2) {
                        n92Var.u0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                ra2 ra2Var = (ra2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    va2 va2Var = ra2Var.y.d;
                    if (va2Var.s) {
                        va2Var.w.set(0, va2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        va2Var.F = j;
                        va2Var.f = va2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                va2 va2Var2 = (va2) obj2;
                ze5 ze5Var = (ze5) obj;
                if (j != 0) {
                    va2Var2.getMessagesController().p5(j, false);
                    va2Var2.c0(va2Var2.getMessagesController().M0(Long.valueOf(j)), ze5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ca2 ca2Var = (ca2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = ef7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                ca2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new o92(ca2Var, (byte) 0), 64);
                return;
            case 10:
                mu2 mu2Var = (mu2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                mu2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                mu2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).j0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                wu2 wu2Var = contactsActivity.V;
                if (wu2Var != null) {
                    wu2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((ng3) obj2).n0((TLRPC.User) obj);
                return;
            case 24:
                qu6 mediaDataController = ((gk3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new hf2((byte) 0));
                        mediaDataController.getMessagesStorage().a.c(new lt6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                ke7 ke7Var = (ke7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ke7Var.a;
                gk3 gk3Var = ((wj3) obj2).b;
                gk3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                gk3Var.getMessagesController().s4(ke7Var);
                uh7 messagesStorage = gk3Var.getMessagesStorage();
                messagesStorage.a.c(new ya7(messagesStorage, ke7Var, (byte) 21));
                return;
            default:
                ((ku3) obj2).a(((xs0) obj).getText().toString().trim());
                return;
        }
    }

    public x72(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public x72(ContactsActivity contactsActivity, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = user;
    }

    private final void i(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
