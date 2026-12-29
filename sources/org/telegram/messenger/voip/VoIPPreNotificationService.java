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
    public static olc pendingCall;
    public static Intent pendingVoIP;
    private static MediaPlayer ringtonePlayer;
    private static final Object sync = new Object();
    private static Vibrator vibrator;

    public static final class State implements VoIPServiceState {
        private final olc call;
        private final int currentAccount;
        private boolean destroyed;
        private final long userId;

        public State(int i, long j, olc olcVar) {
            this.currentAccount = i;
            this.userId = j;
            this.call = olcVar;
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
                jlf jlfVar = jlf.p1;
                if (jlfVar != null) {
                    jlfVar.onStateChanged(getCallState());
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
        public r3c getGroupCall() {
            return null;
        }

        @Override
        public ArrayList<u3c> getGroupParticipants() {
            return null;
        }

        @Override
        public olc getPrivateCall() {
            return this.call;
        }

        @Override
        public k2d getUser() {
            return mk7.w1(this.currentAccount).b2(Long.valueOf(this.userId));
        }

        @Override
        public boolean isCallingVideo() {
            olc olcVar = this.call;
            if (olcVar != null) {
                return olcVar.video;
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

    private static void acknowledge(Context context, int i, olc olcVar, Runnable runnable) {
        if (olcVar instanceof ylc) {
            if (z21.a) {
                ug4.l("Call " + olcVar.id + " was discarded before the voip pre notification started, stopping");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state = currentState;
            if (state != null) {
                state.destroy();
            }
        } else if (n6i.b() && !n6i.a() && ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (z21.a) {
                ug4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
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
            tLObject.id = olcVar.id;
            tLObject.access_hash = olcVar.access_hash;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sua(context, runnable, (byte) 29), 2);
        }
    }

    public static void answer(Context context) {
        ug4.b("VoIPPreNotification.answer()");
        Intent intent = pendingVoIP;
        if (intent == null) {
            ug4.b("VoIPPreNotification.answer(): pending intent is not found");
            return;
        }
        currentState = null;
        intent.getIntExtra("account", t9f.w0);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().acceptIncomingCall();
        } else {
            pendingVoIP.putExtra("openFragment", true);
            if (gyh.d("android.permission.RECORD_AUDIO") && (!isVideo() || gyh.d("android.permission.CAMERA"))) {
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
                    if (z21.a) {
                        ug4.e("Error starting permission activity", e);
                        return;
                    }
                    return;
                }
            }
        }
        dismiss(context, true);
    }

    public static void decline(Context context, int i) {
        ug4.b("VoIPPreNotification.decline(" + i + ")");
        Intent intent = pendingVoIP;
        if (intent != null && pendingCall != null) {
            int intExtra = intent.getIntExtra("account", t9f.w0);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            olc olcVar = pendingCall;
            tLObject.access_hash = olcVar.access_hash;
            tLObject.id = olcVar.id;
            tLMethod.duration = 0;
            tLMethod.connection_id = 0L;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        tLMethod.reason = new rlc((byte) 1);
                    } else {
                        tLMethod.reason = new TLObject();
                    }
                } else {
                    tLMethod.reason = new TLObject();
                }
            } else {
                tLMethod.reason = new rlc((byte) 0);
            }
            ug4.d("discardCall " + tLMethod.reason);
            ConnectionsManager.getInstance(intExtra).sendRequest(tLMethod, new vx0(intExtra, (byte) 9), 2);
            dismiss(context, false);
            return;
        }
        ug4.b("VoIPPreNotification.decline(" + i + "): pending intent or call is not found");
    }

    public static void dismiss(Context context, boolean z) {
        ug4.b("VoIPPreNotification.dismiss()");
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
                mk7.w1(i).f4 = false;
            }
            nm.h3(new uua((byte) 17));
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
        if (z21.a) {
            ug4.l("(VoIPPreNotification) receivedCall response = " + tLObject);
        }
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("error on receivedCall: " + tL_error);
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
        nm.h3(new p1b(tLObject, tL_error, context, runnable, (byte) 29));
    }

    public static void lambda$decline$4(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("(VoIPPreNotification) error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof d2d) {
            mk7.w1(i).d4((d2d) tLObject, false);
        }
        if (z21.a) {
            ug4.b("(VoIPPreNotification) phone.discardCall " + tLObject);
        }
    }

    public static void lambda$dismiss$5() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.k1 && VoIPService.getSharedInstance() == null) {
            launchActivity.k1 = false;
            jlf jlfVar = jlf.p1;
            if (jlfVar != null) {
                jlfVar.d();
            }
            launchActivity.moveTaskToBack(true);
        }
    }

    public static void lambda$show$1(Intent intent, olc olcVar, Context context, int i, long j, boolean z) {
        pendingVoIP = intent;
        pendingCall = olcVar;
        ((NotificationManager) context.getSystemService("notification")).notify(203, makeNotification(context, i, j, olcVar.id, z));
        startRinging(context, i, j);
    }

    public static void lambda$startRinging$0(MediaPlayer mediaPlayer) {
        try {
            ringtonePlayer.start();
        } catch (Throwable th) {
            ug4.g(th, true);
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
        intent.getIntExtra("account", t9f.w0);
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

    public static void show(Context context, Intent intent, olc olcVar) {
        ug4.b("VoIPPreNotification.show()");
        if (olcVar != null && intent != null) {
            olc olcVar2 = pendingCall;
            if (olcVar2 != null && olcVar2.id == olcVar.id) {
                return;
            }
            dismiss(context, false);
            pendingVoIP = intent;
            pendingCall = olcVar;
            int intExtra = intent.getIntExtra("account", t9f.w0);
            long longExtra = intent.getLongExtra("user_id", 0L);
            boolean z = olcVar.video;
            currentState = new State(intExtra, longExtra, olcVar);
            acknowledge(context, intExtra, olcVar, new dmf(intent, olcVar, context, intExtra, longExtra, z));
            return;
        }
        dismiss(context, false);
        ug4.b("VoIPPreNotification.show(): call or intent is null");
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
