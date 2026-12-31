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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPPermissionActivity;
public class VoIPPreNotificationService {
    public static State currentState;
    public static znc pendingCall;
    public static Intent pendingVoIP;
    private static MediaPlayer ringtonePlayer;
    private static final Object sync = new Object();
    private static Vibrator vibrator;

    public static final class State implements VoIPServiceState {
        private final znc call;
        private final int currentAccount;
        private boolean destroyed;
        private final long userId;

        public State(int i, long j, znc zncVar) {
            this.currentAccount = i;
            this.userId = j;
            this.call = zncVar;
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
                mtf mtfVar = mtf.p1;
                if (mtfVar != null) {
                    mtfVar.onStateChanged(getCallState());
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
        public tyb getGroupCall() {
            return null;
        }

        @Override
        public ArrayList<xyb> getGroupParticipants() {
            return null;
        }

        @Override
        public znc getPrivateCall() {
            return this.call;
        }

        @Override
        public s8d getUser() {
            return gg7.w1(this.currentAccount).b2(Long.valueOf(this.userId));
        }

        @Override
        public boolean isCallingVideo() {
            znc zncVar = this.call;
            if (zncVar != null) {
                return zncVar.video;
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

    private static void acknowledge(Context context, int i, znc zncVar, Runnable runnable) {
        if (zncVar instanceof koc) {
            if (n21.a) {
                qe4.l("Call " + zncVar.id + " was discarded before the voip pre notification started, stopping");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state = currentState;
            if (state != null) {
                state.destroy();
            }
        } else if (efi.b() && !efi.a() && ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (n21.a) {
                qe4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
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
            tLObject.id = zncVar.id;
            tLObject.access_hash = zncVar.access_hash;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new boa(context, runnable, (byte) 29), 2);
        }
    }

    public static void answer(Context context) {
        qe4.b("VoIPPreNotification.answer()");
        Intent intent = pendingVoIP;
        if (intent == null) {
            qe4.b("VoIPPreNotification.answer(): pending intent is not found");
            return;
        }
        currentState = null;
        intent.getIntExtra("account", zhf.w0);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().acceptIncomingCall();
        } else {
            pendingVoIP.putExtra("openFragment", true);
            if (l6i.d("android.permission.RECORD_AUDIO") && (!isVideo() || l6i.d("android.permission.CAMERA"))) {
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
                    if (n21.a) {
                        qe4.e("Error starting permission activity", e);
                        return;
                    }
                    return;
                }
            }
        }
        dismiss(context, true);
    }

    public static void decline(Context context, int i) {
        qe4.b("VoIPPreNotification.decline(" + i + ")");
        Intent intent = pendingVoIP;
        if (intent != null && pendingCall != null) {
            int intExtra = intent.getIntExtra("account", zhf.w0);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            znc zncVar = pendingCall;
            tLObject.access_hash = zncVar.access_hash;
            tLObject.id = zncVar.id;
            tLMethod.duration = 0;
            tLMethod.connection_id = 0L;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        tLMethod.reason = new coc((byte) 1);
                    } else {
                        tLMethod.reason = new TLObject();
                    }
                } else {
                    tLMethod.reason = new TLObject();
                }
            } else {
                tLMethod.reason = new coc((byte) 0);
            }
            qe4.d("discardCall " + tLMethod.reason);
            ConnectionsManager.getInstance(intExtra).sendRequest(tLMethod, new kx0(intExtra, (byte) 9), 2);
            dismiss(context, false);
            return;
        }
        qe4.b("VoIPPreNotification.decline(" + i + "): pending intent or call is not found");
    }

    public static void dismiss(Context context, boolean z) {
        qe4.b("VoIPPreNotification.dismiss()");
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
                gg7.w1(i).f4 = false;
            }
            pm.h3(new doa((byte) 17));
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

    public static void lambda$acknowledge$2(TLObject tLObject, jxb jxbVar, Context context, Runnable runnable) {
        if (n21.a) {
            qe4.l("(VoIPPreNotification) receivedCall response = " + tLObject);
        }
        if (jxbVar != null) {
            if (n21.a) {
                qe4.d("error on receivedCall: " + jxbVar);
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

    public static void lambda$acknowledge$3(Context context, Runnable runnable, TLObject tLObject, jxb jxbVar) {
        pm.h3(new cva(tLObject, (Object) jxbVar, (Object) context, (Object) runnable, (byte) 29));
    }

    public static void lambda$decline$4(int i, TLObject tLObject, jxb jxbVar) {
        if (jxbVar != null) {
            if (n21.a) {
                qe4.d("(VoIPPreNotification) error on phone.discardCall: " + jxbVar);
                return;
            }
            return;
        }
        if (tLObject instanceof l8d) {
            gg7.w1(i).d4((l8d) tLObject, false);
        }
        if (n21.a) {
            qe4.b("(VoIPPreNotification) phone.discardCall " + tLObject);
        }
    }

    public static void lambda$dismiss$5() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.k1 && VoIPService.getSharedInstance() == null) {
            launchActivity.k1 = false;
            mtf mtfVar = mtf.p1;
            if (mtfVar != null) {
                mtfVar.d();
            }
            launchActivity.moveTaskToBack(true);
        }
    }

    public static void lambda$show$1(Intent intent, znc zncVar, Context context, int i, long j, boolean z) {
        pendingVoIP = intent;
        pendingCall = zncVar;
        ((NotificationManager) context.getSystemService("notification")).notify(203, makeNotification(context, i, j, zncVar.id, z));
        startRinging(context, i, j);
    }

    public static void lambda$startRinging$0(MediaPlayer mediaPlayer) {
        try {
            ringtonePlayer.start();
        } catch (Throwable th) {
            qe4.g(th, true);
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
        intent.getIntExtra("account", zhf.w0);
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

    public static void show(Context context, Intent intent, znc zncVar) {
        qe4.b("VoIPPreNotification.show()");
        if (zncVar != null && intent != null) {
            znc zncVar2 = pendingCall;
            if (zncVar2 != null && zncVar2.id == zncVar.id) {
                return;
            }
            dismiss(context, false);
            pendingVoIP = intent;
            pendingCall = zncVar;
            int intExtra = intent.getIntExtra("account", zhf.w0);
            long longExtra = intent.getLongExtra("user_id", 0L);
            boolean z = zncVar.video;
            currentState = new State(intExtra, longExtra, zncVar);
            acknowledge(context, intExtra, zncVar, new guf(intent, zncVar, context, intExtra, longExtra, z));
            return;
        }
        dismiss(context, false);
        qe4.b("VoIPPreNotification.show(): call or intent is null");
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
