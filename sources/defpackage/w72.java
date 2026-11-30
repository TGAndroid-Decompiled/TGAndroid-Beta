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
public final class w72 implements vh9, mg7, ed, s9c, l8, yo8, cr2, OnFailureListener, y2a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, a99, f96, e96, q84, b99 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w72(tj tjVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = tjVar;
        this.c = obj;
    }

    @Override
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final gv5 a(mi9 mi9Var) {
        kqb kqbVar = (kqb) this.c;
        b82 b82Var = (b82) ((th2) this.b).c;
        gv5 gv5Var = new gv5(b82Var, kqbVar, mi9Var, false, false, true);
        b82Var.I = gv5Var;
        return gv5Var;
    }

    @Override
    public final void b(Object obj, hl4 hl4Var) {
        ((uj) obj).k((b74) this.c, new uy6(hl4Var, ((na3) this.b).e));
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        String str = (String) this.b;
        oq2 oq2Var = (oq2) this.c;
        try {
            Trace.beginSection(str);
            return oq2Var.f.b0(jm2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void c() {
        ae2 ae2Var = (ae2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (ae2Var.c != null) {
            ae2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            ae2Var.a();
        }
    }

    @Override
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).p0((Context) obj, view, i, f);
                return;
            default:
                ((dk3) obj2).N3((ck3) obj, view, i);
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        gm gmVar;
        uy3 uy3Var = (uy3) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof ny3) || (gmVar = ((ny3) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(uy3Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(gl.M(26.0f), 0, gl.M(26.0f), 0);
        a8Var.setText(sc6.M0(2131751724, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(gl.o());
        a8Var.setOnClickListener(new se3(uy3Var, gmVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = uy3Var.getContext().getDrawable(2131232583).mutate();
        nrb.x(linearLayout, mutate, pqb.G8, uy3Var.J0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        uy3Var.A1 = m8Var;
        m8Var.setClippingEnabled(true);
        uy3Var.A1.g();
        uy3Var.A1.setInputMethodMode(2);
        uy3Var.A1.setSoftInputMode(0);
        uy3Var.A1.setOutsideTouchable(true);
        uy3Var.A1.setAnimationStyle(2131755191);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        uy3Var.A1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - gl.M(49.0f)), iArr[1] - gl.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final n84[] f(Uri uri, Map map) {
        n84 rc3Var;
        sc3 sc3Var = (sc3) this.b;
        ip4 ip4Var = (ip4) this.c;
        if (sc3Var.c.j(ip4Var)) {
            rc3Var = new dhb(sc3Var.c.s(ip4Var), null);
        } else {
            rc3Var = new rc3(ip4Var);
        }
        return new n84[]{rc3Var};
    }

    @Override
    public final void g(rn4 rn4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                gl.d3(new qn1(spannableString, rn4Var, (ef2) obj, (byte) 25));
                return;
            default:
                gl.d3(new qn1(spannableString, rn4Var, (ip2) obj, (byte) 26));
                return;
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yd2) this.b).d0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        tj tjVar = (tj) this.b;
        switch (b) {
            case 20:
                ((uj) obj).w(tjVar, (nu6) this.c);
                return;
            default:
                ((uj) obj).onRenderedFirstFrame(tjVar);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        String str;
        vv4 sv4Var;
        String str2;
        f13 e13Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                x23 x23Var = (x23) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof zn) && z23.b.contains(Integer.valueOf(((zn) exc).getStatusCode()))) {
                    str = "GET_INTERRUPTED";
                } else {
                    str = "GET_NO_CREDENTIALS";
                }
                String str3 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode != -1567968963) {
                    if (hashCode != -154594663) {
                        if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            sv4Var = new jo7(str3);
                        }
                        sv4Var = new uv4(str3, (byte) 2);
                    } else {
                        if (str.equals("GET_INTERRUPTED")) {
                            sv4Var = new wv4(str3);
                        }
                        sv4Var = new uv4(str3, (byte) 2);
                    }
                } else {
                    if (str.equals("GET_CANCELED_TAG")) {
                        sv4Var = new sv4(str3);
                    }
                    sv4Var = new uv4(str3, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal)) {
                    x23Var.f().execute(new w23(x23Var, sv4Var, (byte) 0));
                    return;
                }
                return;
            default:
                e33 e33Var = (e33) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                if ((exc instanceof zn) && z23.b.contains(Integer.valueOf(((zn) exc).getStatusCode()))) {
                    str2 = "CREATE_INTERRUPTED";
                } else {
                    str2 = "CREATE_UNKNOWN";
                }
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                if (str2.equals("CREATE_CANCELED")) {
                    e13Var = new d13(str4);
                } else if (str2.equals("CREATE_INTERRUPTED")) {
                    e13Var = new h13(str4);
                } else {
                    e13Var = new e13(str4, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!m33.a(cancellationSignal2)) {
                    Executor executor = e33Var.g;
                    if (executor != null) {
                        executor.execute(new d33(e33Var, e13Var, (byte) 0));
                        return;
                    } else {
                        us5.e("executor");
                        throw null;
                    }
                }
                return;
        }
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
                m92 m92Var = (m92) obj2;
                m92Var.getClass();
                ((hd) obj).dismiss();
                m92Var.O0 = false;
                if (j != 0) {
                    m92Var.w0 = j;
                    TLRPC.Chat M0 = m92Var.getMessagesController().M0(Long.valueOf(j));
                    m92Var.x0 = M0;
                    TLRPC.ChatFull chatFull = m92Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    if (M0.forum_tabs != m92Var.H0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M0.forum_sidebar != m92Var.I0) {
                        z2 = true;
                    }
                    m92Var.getMessagesController().o5(m92Var.w0, m92Var.F0, m92Var.H0, m92Var.I0);
                    TLRPC.Chat chat = m92Var.x0;
                    chat.forum = m92Var.F0;
                    chat.forum_tabs = m92Var.H0;
                    chat.forum_sidebar = m92Var.I0;
                    if (z || z2) {
                        m92Var.t0(z);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            default:
                qa2 qa2Var = (qa2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    ua2 ua2Var = qa2Var.y.d;
                    if (ua2Var.s) {
                        ua2Var.w.set(0, ua2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        ua2Var.F = j;
                        ua2Var.f = ua2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ua2 ua2Var2 = (ua2) obj2;
                vd5 vd5Var = (vd5) obj;
                if (j != 0) {
                    ua2Var2.getMessagesController().p5(j, false);
                    ua2Var2.b0(ua2Var2.getMessagesController().M0(Long.valueOf(j)), vd5Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ba2 ba2Var = (ba2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = ce7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                ba2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new n92(ba2Var, (byte) 0), 64);
                return;
            case 10:
                lu2 lu2Var = (lu2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                lu2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                lu2Var.finishFragment();
                return;
            case 11:
                ((ContactsActivity) obj2).i0((String) obj);
                return;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                uu2 uu2Var = contactsActivity.V;
                if (uu2Var != null) {
                    uu2Var.b(user2);
                    contactsActivity.V = null;
                    return;
                }
                return;
            case 23:
                ((kg3) obj2).m0((TLRPC.User) obj);
                return;
            case 24:
                ot6 mediaDataController = ((dk3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new gf2((byte) 0));
                        mediaDataController.getMessagesStorage().a.c(new js6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        return;
                    }
                }
                return;
            case 27:
                id7 id7Var = (id7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = id7Var.a;
                dk3 dk3Var = ((uj3) obj2).b;
                dk3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                dk3Var.getMessagesController().s4(id7Var);
                rg7 messagesStorage = dk3Var.getMessagesStorage();
                messagesStorage.a.c(new aa7(messagesStorage, id7Var, (byte) 20));
                return;
            default:
                ((gu3) obj2).a(((xs0) obj).getText().toString().trim());
                return;
        }
    }

    public w72(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public w72(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
