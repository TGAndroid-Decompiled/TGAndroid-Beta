package defpackage;

import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
public final class xxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xxc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        PowerManager.WakeLock wakeLock;
        float f;
        boolean z = true;
        switch (this.a) {
            case 0:
                fyc fycVar = (fyc) this.b;
                String str = (String) this.c;
                fycVar.n0 = false;
                if (fycVar.c == 0) {
                    vxc vxcVar = fycVar.O;
                    if (vxcVar != null) {
                        vxcVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    fycVar.j0 = str.trim();
                    fycVar.k0 = fycVar.b().size();
                    vxc vxcVar2 = fycVar.O;
                    if (vxcVar2 != null) {
                        vxcVar2.setRevertShown(true);
                        fycVar.O.setRebuildNext(true);
                    }
                    fycVar.r();
                    vxc vxcVar3 = fycVar.O;
                    if (vxcVar3 != null) {
                        vxcVar3.setRebuildNext(false);
                        fycVar.O.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    bg4.b("VoiceLive: field: style failed");
                    vxc vxcVar4 = fycVar.O;
                    if (vxcVar4 != null) {
                        vxcVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 1:
                fyc fycVar2 = (fyc) this.b;
                vxc vxcVar5 = (vxc) this.c;
                if (fycVar2.c == 0 && fycVar2.O == vxcVar5 && vxcVar5.Q) {
                    vxcVar5.Q = false;
                    vxcVar5.e0 = -1;
                    vxcVar5.invalidate();
                    return;
                }
                return;
            case 2:
                n7 n7Var = (n7) this.c;
                if (((fyc) this.b).b0 == n7Var) {
                    bm.H3(n7Var);
                    return;
                }
                return;
            case 3:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 4:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((qmc) this.c);
                return;
            case 5:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                eza ezaVar = (eza) ((dzc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new xxc(ezaVar, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                eza ezaVar2 = (eza) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (ezaVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) ezaVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((qmc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 8:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(hi6.M0(2131748497, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new qh6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 9:
                ((lm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 10:
                xr7[] xr7VarArr = (xr7[]) this.b;
                xr7VarArr[0].setOnDismissListener(new yi8((TLRPC.User) this.c, (byte) 17));
                xr7VarArr[0].dismiss();
                return;
            case 11:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((r1d) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((r1d) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((c2d) this.b).h);
                return;
            case 15:
                e2d e2dVar = (e2d) this.b;
                g2d g2dVar = (g2d) this.c;
                e2dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = e2dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = e2dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, e2dVar.j);
                        EGLSurface eGLSurface2 = g2dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(e2dVar.i, eGLSurface2);
                        }
                        g2dVar.h = EGL14.EGL_NO_SURFACE;
                        if (e2dVar.f.length == 0) {
                            e2dVar.b();
                        }
                    }
                    return;
                } finally {
                    g2dVar.b.release();
                }
            case 16:
                ((xmc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                n3d n3dVar = (n3d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!n3dVar.b1 && userFull != null) {
                    n3dVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    n3dVar.d(cardVar);
                    return;
                }
                return;
            case 18:
                r3d r3dVar = (r3d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof i1d) {
                    r3dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(2131623990, hi6.M0(2131742641, null), hi6.M0(2131742640, null)).j();
                    }
                }
                r3dVar.finishFragment();
                return;
            case 19:
                x3d x3dVar = (x3d) this.b;
                x3dVar.getClass();
                ((p95) this.c).C();
                x3dVar.a.h3.O(true);
                return;
            case 20:
                x3d x3dVar2 = (x3d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x3dVar2.getResourceProvider(), x3dVar2.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131742684, null);
                alertDialog$Builder.a.U = hi6.M0(2131742686, null);
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.j(hi6.M0(2131742689, null), new x0a(x3dVar2, (c) this.c, (byte) 29));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                ((de[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((f5d) this.b).h);
                return;
            case 23:
                x6d x6dVar = (x6d) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    x6dVar.a.F0(true);
                    return;
                }
                return;
            case 24:
                c7d c7dVar = (c7d) this.b;
                String str2 = (String) this.c;
                c7dVar.d.clear();
                c7dVar.e.clear();
                c7dVar.f = true;
                c7dVar.F(str2, "", true);
                c7dVar.h = str2;
                c7dVar.f();
                c7dVar.E = null;
                return;
            case 25:
                c7d c7dVar2 = (c7d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = c7dVar2.F;
                lj7.s1(WallpapersListActivity.r0(wallpapersListActivity)).k4(tL_contacts_resolvedPeer.users, false);
                lj7.s1(WallpapersListActivity.s0(wallpapersListActivity)).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = c7dVar2.y;
                c7dVar2.y = null;
                c7dVar2.F(str3, "", false);
                return;
            case 26:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i2 = iArr2[0];
                if (i2 != 0) {
                    connectionsManager.cancelRequest(i2, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 27:
                ((tu) this.b).g0.a((Integer) this.c);
                return;
            case 28:
                c8 c8Var = (c8) this.b;
                if (((s8d) this.c).b() == null) {
                    z = false;
                }
                c8Var.setEnabled(z);
                ViewPropertyAnimator animate = c8Var.animate();
                if (c8Var.isEnabled()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f);
                return;
            default:
                j8d j8dVar = (j8d) this.b;
                lj7 messagesController = j8dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = (String) this.c;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new re7(messagesController, (byte) 2));
                j8dVar.a.h3.O(true);
                return;
        }
    }
}
