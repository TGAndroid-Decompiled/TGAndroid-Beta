package org.telegram.messenger.voip;

import java.util.ArrayList;
public interface VoIPServiceState {
    void acceptIncomingCall();

    void declineIncomingCall();

    long getCallDuration();

    int getCallState();

    a1c getGroupCall();

    ArrayList<d1c> getGroupParticipants();

    wic getPrivateCall();

    qzc getUser();

    boolean isCallingVideo();

    boolean isConference();

    boolean isOutgoing();

    void stopRinging();
}
