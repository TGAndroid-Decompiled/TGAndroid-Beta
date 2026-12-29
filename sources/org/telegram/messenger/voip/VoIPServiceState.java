package org.telegram.messenger.voip;

import java.util.ArrayList;
public interface VoIPServiceState {
    void acceptIncomingCall();

    void declineIncomingCall();

    long getCallDuration();

    int getCallState();

    r3c getGroupCall();

    ArrayList<u3c> getGroupParticipants();

    olc getPrivateCall();

    k2d getUser();

    boolean isCallingVideo();

    boolean isConference();

    boolean isOutgoing();

    void stopRinging();
}
