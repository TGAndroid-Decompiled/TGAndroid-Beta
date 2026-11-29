package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class xmc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xmc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        PowerManager.WakeLock wakeLock;
        switch (this.a) {
            case 0:
                pnc pncVar = (pnc) this.b;
                pncVar.V.a(new ymc(pncVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 1:
                pnc pncVar2 = (pnc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                hoc.T = false;
                hoc.b();
                ViewPropertyAnimator duration = pncVar2.L.animate().setDuration(150L);
                r53 r53Var = r53.f;
                duration.setInterpolator(r53Var).start();
                pncVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                pncVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                pncVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                pncVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                pncVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                pncVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(r53Var).start();
                pncVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(r53Var).start();
                pncVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(r53Var).start();
                valueAnimator.addListener(new fnc(pncVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(r53Var);
                valueAnimator.start();
                return;
            case 2:
                ((VoIPService) this.c).lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                return;
            case 3:
                ((VoIPService) this.c).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                return;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$59((pt1) this.b);
                return;
            case 5:
                wqc wqcVar = (wqc) this.b;
                oqc oqcVar = (oqc) this.c;
                if (wqcVar.c == 0 && wqcVar.L == oqcVar && oqcVar.R) {
                    oqcVar.R = false;
                    oqcVar.f0 = -1;
                    oqcVar.invalidate();
                    return;
                }
                return;
            case 6:
                l7 l7Var = (l7) this.c;
                if (((wqc) this.b).Y == l7Var) {
                    hm.E3(l7Var);
                    return;
                }
                return;
            case 7:
                wqc wqcVar2 = (wqc) this.b;
                String str = (String) this.c;
                wqcVar2.k0 = false;
                if (wqcVar2.c == 0) {
                    oqc oqcVar2 = wqcVar2.L;
                    if (oqcVar2 != null) {
                        oqcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    wqcVar2.g0 = str.trim();
                    wqcVar2.h0 = wqcVar2.b().size();
                    oqc oqcVar3 = wqcVar2.L;
                    if (oqcVar3 != null) {
                        oqcVar3.setRevertShown(true);
                        wqcVar2.L.setRebuildNext(true);
                    }
                    wqcVar2.q();
                    oqc oqcVar4 = wqcVar2.L;
                    if (oqcVar4 != null) {
                        oqcVar4.setRebuildNext(false);
                        wqcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    Log.d("VoiceLive", "field: style failed");
                    oqc oqcVar5 = wqcVar2.L;
                    if (oqcVar5 != null) {
                        oqcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 8:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 9:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((kfc) this.c);
                return;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                nmb nmbVar = (nmb) ((urc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new xmc(nmbVar, atomicBoolean, (byte) 11), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 11:
                nmb nmbVar2 = (nmb) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (nmbVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) nmbVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 12:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((kfc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 13:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(nd6.M0(2131748501, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new xc6(hm.L(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 14:
                ((vh5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 15:
                pn7[] pn7VarArr = (pn7[]) this.b;
                pn7VarArr[0].setOnDismissListener(new pn8((TLRPC.User) this.c, (byte) 16));
                pn7VarArr[0].dismiss();
                return;
            case 16:
                ((ey0) this.b).a((Canvas) this.c);
                return;
            case 17:
                ((huc) this.b).e((Canvas) this.c);
                return;
            case 18:
                ((huc) this.b).f((Canvas) this.c);
                return;
            case 19:
                ((ViewGroup) this.c).removeView(((suc) this.b).h);
                return;
            case 20:
                uuc uucVar = (uuc) this.b;
                wuc wucVar = (wuc) this.c;
                uucVar.getClass();
                try {
                    EGLDisplay eGLDisplay = uucVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = uucVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, uucVar.j);
                        EGLSurface eGLSurface2 = wucVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(uucVar.i, eGLSurface2);
                        }
                        wucVar.h = EGL14.EGL_NO_SURFACE;
                        if (uucVar.f.length == 0) {
                            uucVar.b();
                        }
                    }
                    return;
                } finally {
                    wucVar.b.release();
                }
            case 21:
                ((rfc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 22:
                cwc cwcVar = (cwc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!cwcVar.b1 && userFull != null) {
                    cwcVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    cwcVar.d(cardVar);
                    return;
                }
                return;
            case 23:
                gwc gwcVar = (gwc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof ytc) {
                    gwcVar.getClass();
                    if (d41.a(eVar)) {
                        d41.b0(eVar).I(2131623990, nd6.M0(2131742707, null), nd6.M0(2131742706, null)).j();
                    }
                }
                gwcVar.finishFragment();
                return;
            case 24:
                mwc mwcVar = (mwc) this.b;
                mwcVar.getClass();
                ((d55) this.c).C();
                mwcVar.a.g3.O(true);
                return;
            case 25:
                mwc mwcVar2 = (mwc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mwcVar2.getResourceProvider(), mwcVar2.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131742750, null);
                alertDialog$Builder.a.U = nd6.M0(2131742752, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131742755, null), new sz9(mwcVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 26:
                ((ie[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            case 27:
                ((ViewGroup) this.c).removeView(((vxc) this.b).h);
                return;
            case 28:
                czc czcVar = (czc) this.b;
                int[] iArr = (int[]) this.c;
                int i = iArr[0] - 1;
                iArr[0] = i;
                if (i == 0) {
                    czcVar.a.E0(true);
                    return;
                }
                return;
            default:
                izc izcVar = (izc) this.b;
                String str2 = (String) this.c;
                izcVar.d.clear();
                izcVar.e.clear();
                izcVar.f = true;
                izcVar.F(str2, "", true);
                izcVar.h = str2;
                izcVar.f();
                izcVar.E = null;
                return;
        }
    }

    public xmc(VoIPService voIPService, Object obj, byte b) {
        this.a = b;
        this.c = voIPService;
        this.b = obj;
    }
}
