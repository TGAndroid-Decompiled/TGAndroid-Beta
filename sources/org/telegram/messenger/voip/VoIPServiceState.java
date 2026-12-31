package org.telegram.messenger.voip;

import java.util.ArrayList;
public interface VoIPServiceState {
    void acceptIncomingCall();

    void declineIncomingCall();

    long getCallDuration();

    int getCallState();

    tyb getGroupCall();

    ArrayList<xyb> getGroupParticipants();

    znc getPrivateCall();

    s8d getUser();

    boolean isCallingVideo();

    boolean isConference();

    boolean isOutgoing();

    void stopRinging();
}
