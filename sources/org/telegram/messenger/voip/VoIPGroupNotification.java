package org.telegram.messenger.voip;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public class VoIPGroupNotification {
    public static long currentCallId;
    public static State currentState;
    private static HashSet<Integer> ignoreCalls;
    private static Runnable missRunnable;

    public static final class State implements VoIPServiceState {
        public final long call_id;
        private final int currentAccount;
        private boolean destroyed;
        public final long dialogId;
        private final a1c groupCall;
        private final h4c inputGroupCall;
        public final int msg_id;
        private final ArrayList<d1c> participants;
        private final boolean video;

        public State(int i, long j, long j2, int i2, boolean z, a1c a1cVar, ArrayList<d1c> arrayList) {
            this.currentAccount = i;
            this.dialogId = j;
            this.call_id = j2;
            this.msg_id = i2;
            ?? tLObject = new TLObject();
            this.inputGroupCall = tLObject;
            tLObject.msg_id = i2;
            this.groupCall = a1cVar;
            this.participants = arrayList;
            this.video = z;
        }

        @Override
        public void acceptIncomingCall() {
            VoIPGroupNotification.answer(org.telegram.messenger.a.b, this.currentAccount, this.msg_id);
        }

        @Override
        public void declineIncomingCall() {
            VoIPGroupNotification.decline(org.telegram.messenger.a.b, this.currentAccount, this.msg_id);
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
            return this.groupCall;
        }

        @Override
        public ArrayList<d1c> getGroupParticipants() {
            return this.participants;
        }

        @Override
        public wic getPrivateCall() {
            return null;
        }

        @Override
        public qzc getUser() {
            return gj7.w1(this.currentAccount).b2(Long.valueOf(this.dialogId));
        }

        @Override
        public boolean isCallingVideo() {
            return this.video;
        }

        @Override
        public boolean isConference() {
            return true;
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

    public static void answer(Context context, int i, int i2) {
        Runnable runnable = missRunnable;
        if (runnable != null) {
            nm.r(runnable);
        }
        VoIPPreNotificationService.stopRinging();
        State state = currentState;
        if (state != null && state.msg_id == i2) {
            a1c a1cVar = state.groupCall;
            boolean isCallingVideo = currentState.isCallingVideo();
            currentState = null;
            currentCallId = 0L;
            ((NotificationManager) context.getSystemService("notification")).cancel(203);
            ?? tLObject = new TLObject();
            tLObject.msg_id = i2;
            yhf.g(LaunchActivity.N1, i, tLObject, isCallingVideo, a1cVar, null);
        }
    }

    public static void d(Context context, int i, int i2) {
        decline(context, i, i2);
    }

    public static void decline(Context context, int i, int i2) {
        Runnable runnable = missRunnable;
        if (runnable != null) {
            nm.r(runnable);
        }
        currentState = null;
        currentCallId = 0L;
        ((NotificationManager) context.getSystemService("notification")).cancel(203);
        VoIPPreNotificationService.stopRinging();
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = i2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vx0(i, (byte) 7));
        lhf lhfVar = lhf.p1;
        if (lhfVar != null) {
            lhfVar.d();
        }
    }

    public static void hide(Context context, int i, int i2) {
        State state = currentState;
        if (state != null && state.currentAccount == i && currentState.msg_id == i2) {
            Runnable runnable = missRunnable;
            if (runnable != null) {
                nm.r(runnable);
            }
            currentState = null;
            currentCallId = 0L;
            ((NotificationManager) context.getSystemService("notification")).cancel(203);
            VoIPPreNotificationService.stopRinging();
            lhf lhfVar = lhf.p1;
            if (lhfVar != null) {
                lhfVar.d();
            }
        }
    }

    public static void hideByCallId(Context context, int i, long j) {
        State state = currentState;
        if (state != null && state.currentAccount == i && currentState.call_id == j) {
            Runnable runnable = missRunnable;
            if (runnable != null) {
                nm.r(runnable);
            }
            currentState = null;
            currentCallId = 0L;
            ((NotificationManager) context.getSystemService("notification")).cancel(203);
            VoIPPreNotificationService.stopRinging();
            lhf lhfVar = lhf.p1;
            if (lhfVar != null) {
                lhfVar.d();
            }
        }
    }

    public static void lambda$decline$3(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof ezc) {
            gj7.w1(i).f4((ezc) tLObject, false);
        }
    }

    public static void lambda$request$0(TLObject tLObject, int i, long j, long j2, int i2, boolean z, Context context, String str) {
        if (tLObject instanceof ogd) {
            ogd ogdVar = (ogd) tLObject;
            gj7.w1(i).q4(ogdVar.users, false);
            gj7.w1(i).j4(ogdVar.chats, false);
            currentState = new State(i, j, j2, i2, z, ogdVar.call, ogdVar.participants);
            showNotification(context, i, j2, i2, j, str);
            return;
        }
        HashSet<Integer> hashSet = ignoreCalls;
        if (hashSet == null) {
            hashSet = new HashSet<>();
            ignoreCalls = hashSet;
        }
        hashSet.add(Integer.valueOf(i2));
    }

    public static void lambda$request$1(int i, long j, long j2, int i2, boolean z, Context context, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new vh7(tLObject, i, j, j2, i2, z, context, str));
    }

    public static void open(Context context, int i, int i2) {
        Runnable runnable = missRunnable;
        if (runnable != null) {
            nm.r(runnable);
        }
        VoIPPreNotificationService.stopRinging();
        State state = currentState;
        if (state != null && state.msg_id == i2) {
            ((NotificationManager) context.getSystemService("notification")).cancel(203);
            VoIPPreNotificationService.stopRinging();
            Activity X = nm.X(org.telegram.messenger.a.b);
            if (X == null) {
                X = LaunchActivity.N1;
            }
            if (X != null) {
                lhf.n(X, i);
            }
        }
    }

    public static void request(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        if (Build.VERSION.SDK_INT >= 26 && currentCallId != j2) {
            State state = currentState;
            if (state == null || state.call_id != j2) {
                if (VoIPService.getSharedInstance() != null) {
                    if (currentState != null) {
                        hide(context);
                    }
                } else if (!gj7.w1(i).r4.W2.f) {
                    HashSet<Integer> hashSet = ignoreCalls;
                    if (hashSet == null || !hashSet.contains(Integer.valueOf(i2))) {
                        currentCallId = j2;
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLMethod.call = tLObject;
                        tLObject.msg_id = i2;
                        tLMethod.limit = 3;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new rg7(context, i, j, str, j2, i2, z));
                    }
                }
            }
        }
    }

    private static void showNotification(android.content.Context r21, int r22, long r23, int r25, long r26, java.lang.String r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPGroupNotification.showNotification(android.content.Context, int, long, int, long, java.lang.String):void");
    }

    public static void hide(Context context) {
        State state = currentState;
        if (state == null) {
            return;
        }
        hide(context, state.currentAccount, currentState.msg_id);
    }
}
