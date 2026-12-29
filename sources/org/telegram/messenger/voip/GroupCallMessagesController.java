package org.telegram.messenger.voip;

import android.util.LongSparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonBuilder;
public class GroupCallMessagesController extends ph0 {
    private static volatile GroupCallMessagesController[] Instance = new GroupCallMessagesController[4];
    private final LongSparseArray<MessagesList> callMessagesList;
    private final LongSparseArray<List<CallMessageListener>> callMessagesListeners;
    private final Set<String> sentMessageIds;

    public interface CallMessageListener {
        void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage);

        void onPopGroupCallMessage();
    }

    private GroupCallMessagesController(int i) {
        super(i);
        this.callMessagesListeners = new LongSparseArray<>();
        this.callMessagesList = new LongSparseArray<>();
        this.sentMessageIds = ConcurrentHashMap.newKeySet();
    }

    public static GroupCallMessagesController getInstance(int i) {
        GroupCallMessagesController groupCallMessagesController;
        GroupCallMessagesController groupCallMessagesController2 = Instance[i];
        if (groupCallMessagesController2 == null) {
            synchronized (GroupCallMessagesController.class) {
                groupCallMessagesController = Instance[i];
                if (groupCallMessagesController == null) {
                    GroupCallMessagesController[] groupCallMessagesControllerArr = Instance;
                    GroupCallMessagesController groupCallMessagesController3 = new GroupCallMessagesController(i);
                    groupCallMessagesControllerArr[i] = groupCallMessagesController3;
                    groupCallMessagesController = groupCallMessagesController3;
                }
            }
            return groupCallMessagesController;
        }
        return groupCallMessagesController2;
    }

    private byte[] groupCallMessageDecrypt(long j, long j2, byte[] bArr) {
        ConferenceCall conferenceCall;
        r3c r3cVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.currentAccount || (conferenceCall = sharedInstance.conference) == null || (r3cVar = conferenceCall.groupCall) == null || r3cVar.id != j) {
            return null;
        }
        long callId = conferenceCall.getCallId();
        if (callId == -1) {
            return null;
        }
        return groupCallMessageDecryptImpl(callId, j2, bArr);
    }

    private static native byte[] groupCallMessageDecryptImpl(long j, long j2, byte[] bArr);

    private static native byte[] groupCallMessageEncryptImpl(long j, byte[] bArr);

    public void lambda$processUpdate$3(long r10, long r12, byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.GroupCallMessagesController.lambda$processUpdate$3(long, long, byte[]):void");
    }

    public static void lambda$sendCallMessage$4(GroupCallMessage groupCallMessage) {
        groupCallMessage.setIsSendDelayed(true);
        groupCallMessage.notifyStateUpdate();
    }

    public void lambda$sendCallMessage$5(String str) {
        this.sentMessageIds.remove(str);
    }

    public void lambda$sendCallMessage$6(Runnable runnable, GroupCallMessage groupCallMessage, long j, long j2, TLObject tLObject, TLRPC.TL_error tL_error) {
        eyc eycVar;
        y6c y6cVar;
        s3c s3cVar;
        nm.r(runnable);
        groupCallMessage.setIsSendDelayed(false);
        if (mob.d(psb.boolTrue, tLObject)) {
            groupCallMessage.setIsSendConfirmed(true);
        } else if (mob.d(psb.boolFalse, tLObject)) {
            groupCallMessage.setIsSendError(true);
        } else if (tLObject instanceof y1d) {
            groupCallMessage.setIsSendConfirmed(true);
            y1d y1dVar = (y1d) tLObject;
            ArrayList arrayList = new ArrayList(y1dVar.updates);
            rvc rvcVar = y1dVar.update;
            if (rvcVar != null) {
                arrayList.add(rvcVar);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rvc rvcVar2 = (rvc) obj;
                if ((rvcVar2 instanceof eyc) && (y6cVar = (eycVar = (eyc) rvcVar2).call) != null && y6cVar.id == j && (s3cVar = eycVar.message) != null && gj3.n(s3cVar.from_id) == j2) {
                    String str = j + "_" + eycVar.message.id;
                    if (this.sentMessageIds.add(str)) {
                        nm.i3(new va5(this, str, (byte) 5), 60000L);
                    }
                }
            }
            getMessagesController().d4(y1dVar, false);
        }
        nm.h3(new bh5(groupCallMessage, (byte) 1));
    }

    public void lambda$pushMessageToList$7(long j) {
        MessagesList messagesList = this.callMessagesList.get(j);
        if (messagesList != null) {
            messagesList.pop();
            if (messagesList.isEmpty()) {
                this.callMessagesList.remove(j);
            }
            List<CallMessageListener> list = this.callMessagesListeners.get(j);
            if (list != null) {
                for (CallMessageListener callMessageListener : list) {
                    callMessageListener.onPopGroupCallMessage();
                }
            }
            List<CallMessageListener> list2 = this.callMessagesListeners.get(0L);
            if (list2 != null) {
                for (CallMessageListener callMessageListener2 : list2) {
                    callMessageListener2.onPopGroupCallMessage();
                }
            }
        }
    }

    public void lambda$processUpdate$2(long j, GroupCallMessage groupCallMessage) {
        MessagesList messagesList = this.callMessagesList.get(j);
        if (messagesList == null) {
            messagesList = new MessagesList(0);
            this.callMessagesList.put(j, messagesList);
        }
        if (!messagesList.push(groupCallMessage)) {
            return;
        }
        List<CallMessageListener> list = this.callMessagesListeners.get(j);
        if (list != null) {
            for (CallMessageListener callMessageListener : list) {
                callMessageListener.onNewGroupCallMessage(j, groupCallMessage);
            }
        }
        List<CallMessageListener> list2 = this.callMessagesListeners.get(0L);
        if (list2 != null) {
            for (CallMessageListener callMessageListener2 : list2) {
                callMessageListener2.onNewGroupCallMessage(j, groupCallMessage);
            }
        }
        nm.i3(new tu(this, j, (byte) 17), getAppGlobalConfig().J.g(TimeUnit.MILLISECONDS));
    }

    public List<GroupCallMessage> getCallMessages(long j) {
        MessagesList messagesList = this.callMessagesList.get(j);
        if (messagesList != null) {
            return new ArrayList(messagesList.messages);
        }
        return new ArrayList();
    }

    public void processUpdate(eyc eycVar) {
        long j = eycVar.call.id;
        long n = gj3.n(eycVar.message.from_id);
        long j2 = eycVar.message.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if ((sharedInstance == null || sharedInstance.getAccount() != this.currentAccount || !sharedInstance.isConference()) && getUserConfig().n != n) {
            if (this.sentMessageIds.contains(j + "_" + j2)) {
                return;
            }
            nm.h3(new dh5(this, j, new GroupCallMessage(this.currentAccount, n, j2, eycVar.message.message), (byte) 2));
        }
    }

    public boolean sendCallMessage(long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, y6c y6cVar) {
        TLMethod<?> tLMethod;
        r3c r3cVar;
        byte[] groupCallMessageEncryptImpl;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getAccount() == this.currentAccount) {
            getSendMessagesHelper().getClass();
            long D = oha.D();
            if (sharedInstance.isConference()) {
                ConferenceCall conferenceCall = sharedInstance.conference;
                if (conferenceCall != null && (r3cVar = conferenceCall.groupCall) != null && r3cVar.id == j2) {
                    long callId = conferenceCall.getCallId();
                    if (callId != -1) {
                        TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer216 = new TLRPC.TL_groupCallMessage_layer216();
                        tL_groupCallMessage_layer216.message = tL_textWithEntities;
                        tL_groupCallMessage_layer216.random_id = D;
                        JSONObject serialize = TLJsonBuilder.serialize(tL_groupCallMessage_layer216);
                        if (serialize != null && (groupCallMessageEncryptImpl = groupCallMessageEncryptImpl(callId, serialize.toString().getBytes(StandardCharsets.UTF_8))) != null) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.call = y6cVar;
                            tLMethod2.encrypted_message = groupCallMessageEncryptImpl;
                            tLMethod = tLMethod2;
                        }
                    }
                }
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.call = y6cVar;
                tLMethod3.message = tL_textWithEntities;
                tLMethod3.random_id = D;
                tLMethod = tLMethod3;
            }
            TLMethod<?> tLMethod4 = tLMethod;
            GroupCallMessage groupCallMessage = new GroupCallMessage(this.currentAccount, j, D, tL_textWithEntities);
            groupCallMessage.setIsOut(true);
            lambda$processUpdate$2(j2, groupCallMessage);
            bh5 bh5Var = new bh5(groupCallMessage, (byte) 0);
            nm.i3(bh5Var, 1000L);
            getConnectionsManager().sendRequest(tLMethod4, new ch5(this, bh5Var, groupCallMessage, j2, j));
            return true;
        }
        return false;
    }

    public void subscribeToCallMessages(long j, CallMessageListener callMessageListener) {
        List<CallMessageListener> list = this.callMessagesListeners.get(j);
        if (list == null) {
            list = new ArrayList<>();
            this.callMessagesListeners.put(j, list);
        }
        list.add(callMessageListener);
    }

    public void unsubscribeFromCallMessages(long j, CallMessageListener callMessageListener) {
        List<CallMessageListener> list = this.callMessagesListeners.get(j);
        if (list != null) {
            list.remove(callMessageListener);
            if (list.isEmpty()) {
                this.callMessagesListeners.remove(j);
            }
        }
    }

    public static class MessagesList {
        private final List<GroupCallMessage> messages;
        private final Set<Long> randomIds;

        private MessagesList() {
            this.messages = new ArrayList();
            this.randomIds = new HashSet();
        }

        public boolean isEmpty() {
            return this.messages.isEmpty();
        }

        public void pop() {
            if (!this.messages.isEmpty()) {
                List<GroupCallMessage> list = this.messages;
                long j = list.remove(list.size() - 1).randomId;
                if (j != 0) {
                    this.randomIds.remove(Long.valueOf(j));
                }
            }
        }

        public boolean push(GroupCallMessage groupCallMessage) {
            long j = groupCallMessage.randomId;
            if (j != 0 && !this.randomIds.add(Long.valueOf(j))) {
                return false;
            }
            this.messages.add(0, groupCallMessage);
            return true;
        }

        public MessagesList(int i) {
            this();
        }
    }

    public void processUpdate(dyc dycVar) {
        long j = dycVar.call.id;
        long n = gj3.n(dycVar.from_id);
        byte[] bArr = dycVar.encrypted_message;
        if (getUserConfig().n == n) {
            return;
        }
        Utilities.e.b(new p50(this, j, n, bArr, (byte) 4));
    }
}
