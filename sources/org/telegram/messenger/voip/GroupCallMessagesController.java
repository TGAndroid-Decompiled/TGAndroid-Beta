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
public class GroupCallMessagesController extends jh0 {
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
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.getAccount() != this.currentAccount || (conferenceCall = sharedInstance.conference) == null || (tybVar = conferenceCall.groupCall) == null || tybVar.id != j) {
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

    public void lambda$sendCallMessage$6(Runnable runnable, GroupCallMessage groupCallMessage, long j, long j2, TLObject tLObject, jxb jxbVar) {
        m4d m4dVar;
        c2c c2cVar;
        vyb vybVar;
        pm.r(runnable);
        groupCallMessage.setIsSendDelayed(false);
        if (loa.d(flb.boolTrue, tLObject)) {
            groupCallMessage.setIsSendConfirmed(true);
        } else if (loa.d(flb.boolFalse, tLObject)) {
            groupCallMessage.setIsSendError(true);
        } else if (tLObject instanceof g8d) {
            groupCallMessage.setIsSendConfirmed(true);
            g8d g8dVar = (g8d) tLObject;
            ArrayList arrayList = new ArrayList(g8dVar.updates);
            a2d a2dVar = g8dVar.update;
            if (a2dVar != null) {
                arrayList.add(a2dVar);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a2d a2dVar2 = (a2d) obj;
                if ((a2dVar2 instanceof m4d) && (c2cVar = (m4dVar = (m4d) a2dVar2).call) != null && c2cVar.id == j && (vybVar = m4dVar.message) != null && nth.n(vybVar.from_id) == j2) {
                    String str = j + "_" + m4dVar.message.id;
                    if (this.sentMessageIds.add(str)) {
                        pm.i3(new b85(this, str, (byte) 5), 60000L);
                    }
                }
            }
            getMessagesController().d4(g8dVar, false);
        }
        pm.h3(new ee5(groupCallMessage, (byte) 0));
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
        pm.i3(new uu(this, j, (byte) 17), getAppGlobalConfig().J.g(TimeUnit.MILLISECONDS));
    }

    public List<GroupCallMessage> getCallMessages(long j) {
        MessagesList messagesList = this.callMessagesList.get(j);
        if (messagesList != null) {
            return new ArrayList(messagesList.messages);
        }
        return new ArrayList();
    }

    public void processUpdate(m4d m4dVar) {
        long j = m4dVar.call.id;
        long n = nth.n(m4dVar.message.from_id);
        long j2 = m4dVar.message.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if ((sharedInstance == null || sharedInstance.getAccount() != this.currentAccount || !sharedInstance.isConference()) && getUserConfig().n != n) {
            if (this.sentMessageIds.contains(j + "_" + j2)) {
                return;
            }
            pm.h3(new ge5(this, j, new GroupCallMessage(this.currentAccount, n, j2, m4dVar.message.message), (byte) 2));
        }
    }

    public boolean sendCallMessage(long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, c2c c2cVar) {
        TLMethod<?> tLMethod;
        tyb tybVar;
        byte[] groupCallMessageEncryptImpl;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getAccount() == this.currentAccount) {
            getSendMessagesHelper().getClass();
            long D = hba.D();
            if (sharedInstance.isConference()) {
                ConferenceCall conferenceCall = sharedInstance.conference;
                if (conferenceCall != null && (tybVar = conferenceCall.groupCall) != null && tybVar.id == j2) {
                    long callId = conferenceCall.getCallId();
                    if (callId != -1) {
                        TLRPC.TL_groupCallMessage_layer216 tL_groupCallMessage_layer216 = new TLRPC.TL_groupCallMessage_layer216();
                        tL_groupCallMessage_layer216.message = tL_textWithEntities;
                        tL_groupCallMessage_layer216.random_id = D;
                        JSONObject serialize = TLJsonBuilder.serialize(tL_groupCallMessage_layer216);
                        if (serialize != null && (groupCallMessageEncryptImpl = groupCallMessageEncryptImpl(callId, serialize.toString().getBytes(StandardCharsets.UTF_8))) != null) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.call = c2cVar;
                            tLMethod2.encrypted_message = groupCallMessageEncryptImpl;
                            tLMethod = tLMethod2;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.call = c2cVar;
                tLMethod3.message = tL_textWithEntities;
                tLMethod3.random_id = D;
                tLMethod = tLMethod3;
            }
            TLMethod<?> tLMethod4 = tLMethod;
            GroupCallMessage groupCallMessage = new GroupCallMessage(this.currentAccount, j, D, tL_textWithEntities);
            groupCallMessage.setIsOut(true);
            lambda$processUpdate$2(j2, groupCallMessage);
            ee5 ee5Var = new ee5(groupCallMessage, (byte) 1);
            pm.i3(ee5Var, 1000L);
            getConnectionsManager().sendRequest(tLMethod4, new fe5(this, ee5Var, groupCallMessage, j2, j));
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

    public void processUpdate(l4d l4dVar) {
        long j = l4dVar.call.id;
        long n = nth.n(l4dVar.from_id);
        byte[] bArr = l4dVar.encrypted_message;
        if (getUserConfig().n == n) {
            return;
        }
        Utilities.e.b(new k50(this, j, n, bArr, (byte) 4));
    }
}
