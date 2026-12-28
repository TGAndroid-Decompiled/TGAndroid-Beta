package org.telegram.messenger.voip;

import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Vibrator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPPermissionActivity;
public class VoIPPreNotificationService {
    public static State currentState;
    public static wic pendingCall;
    public static Intent pendingVoIP;
    private static MediaPlayer ringtonePlayer;
    private static final Object sync = new Object();
    private static Vibrator vibrator;

    public static final class State implements VoIPServiceState {
        private final wic call;
        private final int currentAccount;
        private boolean destroyed;
        private final long userId;

        public State(int i, long j, wic wicVar) {
            this.currentAccount = i;
            this.userId = j;
            this.call = wicVar;
        }

        @Override
        public void acceptIncomingCall() {
            VoIPPreNotificationService.answer(org.telegram.messenger.a.b);
        }

        @Override
        public void declineIncomingCall() {
            VoIPPreNotificationService.decline(org.telegram.messenger.a.b, 1);
        }

        public void destroy() {
            if (!this.destroyed) {
                this.destroyed = true;
                lhf lhfVar = lhf.p1;
                if (lhfVar != null) {
                    lhfVar.onStateChanged(getCallState());
                }
            }
        }

        @Override
        public final long getCallDuration() {
            return 0L;
        }

        @Override
        public int getCallState() {
            if (this.destroyed) {
                return 11;
            }
            return 15;
        }

        @Override
        public a1c getGroupCall() {
            return null;
        }

        @Override
        public ArrayList<d1c> getGroupParticipants() {
            return null;
        }

        @Override
        public wic getPrivateCall() {
            return this.call;
        }

        @Override
        public qzc getUser() {
            return gj7.w1(this.currentAccount).b2(Long.valueOf(this.userId));
        }

        @Override
        public boolean isCallingVideo() {
            wic wicVar = this.call;
            if (wicVar != null) {
                return wicVar.video;
            }
            return false;
        }

        @Override
        public boolean isConference() {
            return false;
        }

        @Override
        public boolean isOutgoing() {
            return false;
        }

        @Override
        public void stopRinging() {
            VoIPPreNotificationService.stopRinging();
        }
    }

    private static void acknowledge(Context context, int i, wic wicVar, Runnable runnable) {
        if (wicVar instanceof gjc) {
            if (y21.a) {
                tg4.l("Call " + wicVar.id + " was discarded before the voip pre notification started, stopping");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state = currentState;
            if (state != null) {
                state.destroy();
            }
        } else if (v2i.b() && !v2i.a() && ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (y21.a) {
                tg4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state2 = currentState;
            if (state2 != null) {
                state2.destroy();
            }
        } else {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            tLObject.id = wicVar.id;
            tLObject.access_hash = wicVar.access_hash;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ata(context, runnable, (byte) 28), 2);
        }
    }

    public static void answer(Context context) {
        tg4.b("VoIPPreNotification.answer()");
        Intent intent = pendingVoIP;
        if (intent == null) {
            tg4.b("VoIPPreNotification.answer(): pending intent is not found");
            return;
        }
        currentState = null;
        intent.getIntExtra("account", b6f.w0);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().acceptIncomingCall();
        } else {
            pendingVoIP.putExtra("openFragment", true);
            if (nuh.d("android.permission.RECORD_AUDIO") && (!isVideo() || nuh.d("android.permission.CAMERA"))) {
                int i = Build.VERSION.SDK_INT;
                Intent intent2 = pendingVoIP;
                if (i >= 26) {
                    context.startForegroundService(intent2);
                } else {
                    context.startService(intent2);
                }
                pendingVoIP = null;
            } else {
                try {
                    PendingIntent.getActivity(context, 0, new Intent(context, VoIPPermissionActivity.class).addFlags(268435456), 1107296256).send();
                    return;
                } catch (Exception e) {
                    if (y21.a) {
                        tg4.e("Error starting permission activity", e);
                        return;
                    }
                    return;
                }
            }
        }
        dismiss(context, true);
    }

    public static void decline(Context context, int i) {
        tg4.b("VoIPPreNotification.decline(" + i + ")");
        Intent intent = pendingVoIP;
        if (intent != null && pendingCall != null) {
            int intExtra = intent.getIntExtra("account", b6f.w0);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            wic wicVar = pendingCall;
            tLObject.access_hash = wicVar.access_hash;
            tLObject.id = wicVar.id;
            tLMethod.duration = 0;
            tLMethod.connection_id = 0L;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        tLMethod.reason = new zic((byte) 1);
                    } else {
                        tLMethod.reason = new TLObject();
                    }
                } else {
                    tLMethod.reason = new TLObject();
                }
            } else {
                tLMethod.reason = new zic((byte) 0);
            }
            tg4.d("discardCall " + tLMethod.reason);
            ConnectionsManager.getInstance(intExtra).sendRequest(tLMethod, new vx0(intExtra, (byte) 9), 2);
            dismiss(context, false);
            return;
        }
        tg4.b("VoIPPreNotification.decline(" + i + "): pending intent or call is not found");
    }

    public static void dismiss(Context context, boolean z) {
        tg4.b("VoIPPreNotification.dismiss()");
        pendingVoIP = null;
        pendingCall = null;
        State state = currentState;
        if (state != null) {
            state.destroy();
        }
        ((NotificationManager) context.getSystemService("notification")).cancel(203);
        stopRinging();
        if (!z) {
            for (int i = 0; i < 4; i++) {
                gj7.w1(i).f4 = false;
            }
            nm.h3(new u0b((byte) 13));
        }
    }

    public static State getState() {
        return currentState;
    }

    public static boolean isVideo() {
        Intent intent = pendingVoIP;
        if (intent == null || !intent.getBooleanExtra("video", false)) {
            return false;
        }
        return true;
    }

    public static void lambda$acknowledge$2(TLObject tLObject, TLRPC.TL_error tL_error, Context context, Runnable runnable) {
        if (y21.a) {
            tg4.l("(VoIPPreNotification) receivedCall response = " + tLObject);
        }
        if (tL_error != null) {
            if (y21.a) {
                tg4.d("error on receivedCall: " + tL_error);
            }
            pendingVoIP = null;
            pendingCall = null;
            State state = currentState;
            if (state != null) {
                state.destroy();
            }
            dismiss(context, false);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public static void lambda$acknowledge$3(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new k0b(context, runnable, tLObject, tL_error));
    }

    public static void lambda$decline$4(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (y21.a) {
                tg4.d("(VoIPPreNotification) error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof jzc) {
            gj7.w1(i).f4((jzc) tLObject, false);
        }
        if (y21.a) {
            tg4.b("(VoIPPreNotification) phone.discardCall " + tLObject);
        }
    }

    public static void lambda$dismiss$5() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.k1 && VoIPService.getSharedInstance() == null) {
            launchActivity.k1 = false;
            lhf lhfVar = lhf.p1;
            if (lhfVar != null) {
                lhfVar.d();
            }
            launchActivity.moveTaskToBack(true);
        }
    }

    public static void lambda$show$1(Intent intent, wic wicVar, Context context, int i, long j, boolean z) {
        pendingVoIP = intent;
        pendingCall = wicVar;
        ((NotificationManager) context.getSystemService("notification")).notify(203, makeNotification(context, i, j, wicVar.id, z));
        startRinging(context, i, j);
    }

    public static void lambda$startRinging$0(MediaPlayer mediaPlayer) {
        try {
            ringtonePlayer.start();
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    private static android.app.Notification makeNotification(android.content.Context r16, int r17, long r18, long r20, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPPreNotificationService.makeNotification(android.content.Context, int, long, long, boolean):android.app.Notification");
    }

    public static boolean open(Context context) {
        if (VoIPService.getSharedInstance() != null) {
            return true;
        }
        Intent intent = pendingVoIP;
        if (intent == null || pendingCall == null) {
            return false;
        }
        intent.getIntExtra("account", b6f.w0);
        pendingVoIP.putExtra("openFragment", true);
        pendingVoIP.putExtra("accept", false);
        int i = Build.VERSION.SDK_INT;
        Intent intent2 = pendingVoIP;
        if (i >= 26) {
            context.startForegroundService(intent2);
        } else {
            context.startService(intent2);
        }
        pendingVoIP = null;
        dismiss(context, true);
        return true;
    }

    public static void show(Context context, Intent intent, wic wicVar) {
        tg4.b("VoIPPreNotification.show()");
        if (wicVar != null && intent != null) {
            wic wicVar2 = pendingCall;
            if (wicVar2 != null && wicVar2.id == wicVar.id) {
                return;
            }
            dismiss(context, false);
            pendingVoIP = intent;
            pendingCall = wicVar;
            int intExtra = intent.getIntExtra("account", b6f.w0);
            long longExtra = intent.getLongExtra("user_id", 0L);
            boolean z = wicVar.video;
            currentState = new State(intExtra, longExtra, wicVar);
            acknowledge(context, intExtra, wicVar, new hif(intent, wicVar, context, intExtra, longExtra, z));
            return;
        }
        dismiss(context, false);
        tg4.b("VoIPPreNotification.show(): call or intent is null");
    }

    public static void startRinging(android.content.Context r12, int r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPPreNotificationService.startRinging(android.content.Context, int, long):void");
    }

    public static void stopRinging() {
        synchronized (sync) {
            MediaPlayer mediaPlayer = ringtonePlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                ringtonePlayer.release();
                ringtonePlayer = null;
            }
        }
        Vibrator vibrator2 = vibrator;
        if (vibrator2 != null) {
            vibrator2.cancel();
            vibrator = null;
        }
    }
}
