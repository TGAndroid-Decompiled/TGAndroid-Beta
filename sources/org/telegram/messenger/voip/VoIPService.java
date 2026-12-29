package org.telegram.messenger.voip;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Icon;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.media.MediaRouter;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.Vibrator;
import android.telecom.CallAudioState;
import android.telecom.Connection;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.KeyEvent;
import android.widget.Toast;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public class VoIPService extends Service implements SensorEventListener, AudioManager.OnAudioFocusChangeListener, ax7, VoIPServiceState {
    public static final String ACTION_HEADSET_PLUG = "android.intent.action.HEADSET_PLUG";
    public static final int AUDIO_ROUTE_BLUETOOTH = 2;
    public static final int AUDIO_ROUTE_EARPIECE = 0;
    public static final int AUDIO_ROUTE_SPEAKER = 1;
    public static final int CALL_MIN_LAYER = 65;
    public static final int CAPTURE_DEVICE_CAMERA = 0;
    public static final int CAPTURE_DEVICE_SCREEN = 1;
    public static final int DISCARD_REASON_CONVERT = 5;
    public static final int DISCARD_REASON_DISCONNECT = 2;
    public static final int DISCARD_REASON_HANGUP = 1;
    public static final int DISCARD_REASON_LINE_BUSY = 4;
    public static final int DISCARD_REASON_MISSED = 3;
    private static final int ID_INCOMING_CALL_NOTIFICATION = 202;
    public static final int ID_INCOMING_CALL_PRENOTIFICATION = 203;
    private static final int ID_ONGOING_CALL_NOTIFICATION = 201;
    private static final int MAX_PENDING_SIGNALING_DATA = 256;
    private static final int PROXIMITY_SCREEN_OFF_WAKE_LOCK = 32;
    public static final int QUALITY_FULL = 2;
    public static final int QUALITY_MEDIUM = 1;
    public static final int QUALITY_SMALL = 0;
    private static final long RTMP_STREAM_OUTPUT = Long.MIN_VALUE;
    public static final int STATE_BUSY = 17;
    public static final int STATE_CREATING = 6;
    public static final int STATE_ENDED = 11;
    public static final int STATE_ESTABLISHED = 3;
    public static final int STATE_EXCHANGING_KEYS = 12;
    public static final int STATE_FAILED = 4;
    public static final int STATE_HANGING_UP = 10;
    public static final int STATE_RECONNECTING = 5;
    public static final int STATE_REQUESTING = 14;
    public static final int STATE_RINGING = 16;
    public static final int STATE_WAITING = 13;
    public static final int STATE_WAITING_INCOMING = 15;
    public static final int STATE_WAIT_INIT = 1;
    public static final int STATE_WAIT_INIT_ACK = 2;
    public static NativeInstance.AudioLevelsCallback audioLevelsCallback;
    public static olc callIShouldHavePutIntoIntent;
    private static Runnable setModeRunnable;
    private static VoIPService sharedInstance;
    private byte[] a_or_b;
    private boolean audioConfigured;
    private AudioDeviceCallback audioDeviceCallback;
    private byte[] authKey;
    private boolean bluetoothScoActive;
    private boolean bluetoothScoConnecting;
    private boolean broadcastListenerRejoining;
    private y11 broadcastListenerSession;
    private BluetoothAdapter btAdapter;
    private int callDiscardReason;
    private int callReqId;
    private long callStartTime;
    private bxb chat;
    private int checkRequestId;
    private int classGuid;
    private AudioManager.OnCommunicationDeviceChangedListener communicationDeviceListener;
    public ConferenceCall conference;
    private Runnable connectingSoundRunnable;
    public long convertingFromCallWithUserId;
    private NativeInstance convertingVoip;
    private PowerManager.WakeLock cpuWakelock;
    private boolean createGroupCall;
    public String currentBluetoothDeviceName;
    public boolean currentGroupModeStreaming;
    private Runnable delayedStartOutgoingCall;
    private boolean didDeleteConnectionServiceContact;
    private boolean endCallAfterRequest;
    boolean fetchingBluetoothDeviceName;
    private boolean forceRating;
    private int foregroundId;
    private Notification foregroundNotification;
    private boolean foregroundStarted;
    private byte[] g_a;
    private byte[] g_a_hash;
    private boolean gotMediaProjection;
    public oe2 groupCall;
    private volatile CountDownLatch groupCallBottomSheetLatch;
    private g8c groupCallPeer;
    private boolean hasAudioFocus;
    public boolean hasFewPeers;
    private boolean instantAccept;
    private long[] inviteUsers;
    private HashSet<Long> inviteUsersToConference;
    private boolean inviteUsersToConferenceVideo;
    private boolean isBtHeadsetConnected;
    private volatile boolean isCallEnded;
    private boolean isHeadsetPlugged;
    private boolean isOutgoing;
    private boolean isPrivateScreencast;
    private boolean isProximityNear;
    public boolean isRtmpStream;
    private boolean isVideoAvailable;
    private y6c joinConference;
    private r3c joinConferenceCall;
    private String joinHash;
    private long keyFingerprint;
    private String lastError;
    private int lastForegroundType;
    private r3c lastGroupCallUpdate;
    private String lastLogFilePath;
    private NetworkInfo lastNetInfo;
    private SensorEvent lastSensorEvent;
    private long lastTypingTimeSend;
    private Boolean mHasEarpiece;
    private boolean micMute;
    public boolean micSwitching;
    private Boolean muteOnStart;
    private d0c myParams;
    private boolean needPlayEndSound;
    private boolean needRateCall;
    private boolean needSendDebugLog;
    private boolean needSwitchToBluetoothAfterScoActivates;
    private boolean notificationsDisabled;
    private Runnable onDestroyRunnable;
    private boolean playedConnectedSound;
    private boolean playingSound;
    private Instance.TrafficStats prevTrafficStats;
    public olc privateCall;
    private PowerManager.WakeLock proximityWakelock;
    private boolean reconnectScreenCapture;
    private MediaPlayer ringtonePlayer;
    private p1a rtmpStreamPlayer;
    private boolean rtmpStreamPlayerStarted;
    private boolean rtmpStreamRejoining;
    private q1a rtmpStreamVideoSinks;
    private int scheduleDate;
    private Runnable shortPollRunnable;
    private int signalBarCount;
    private NativeInstance signalingTarget;
    private long signalingTargetCallId;
    private SoundPool soundPool;
    private int spAllowTalkId;
    private int spBusyId;
    private int spConnectingId;
    private int spEndId;
    private int spFailedID;
    private int spPlayId;
    private int spRingbackID;
    private int spStartRecordId;
    private int spVoiceChatConnecting;
    private int spVoiceChatEndId;
    private int spVoiceChatStartId;
    private boolean speakerphoneStateToSet;
    private boolean startedRinging;
    private boolean switchingAccount;
    private boolean switchingCamera;
    private boolean switchingStream;
    private Runnable switchingStreamTimeoutRunnable;
    private CallConnection systemCallConnection;
    private Runnable timeoutRunnable;
    private boolean unmutedByHold;
    private Runnable updateNotificationRunnable;
    private k2d user;
    private Vibrator vibrator;
    public boolean videoCall;
    private boolean wasConnected;
    private boolean wasEstablished;
    public static final boolean USE_CONNECTION_SERVICE = isDeviceCompatibleWithConnectionServiceAPI();
    private static final Object sync = new Object();
    private int currentAccount = -1;
    private int currentState = 0;
    private boolean isFrontFaceCamera = true;
    private int previousAudioOutput = -1;
    private ArrayList<StateListener> stateListeners = new ArrayList<>();
    private int remoteVideoState = 0;
    private int[] mySource = new int[2];
    private NativeInstance[] tgVoip = new NativeInstance[2];
    private final Object signalingLock = new Object();
    private final ArrayList<nzc> pendingSignalingData = new ArrayList<>();
    private long[] captureDevice = new long[2];
    private int[] videoState = {0, 0};
    private int remoteAudioState = 1;
    private int audioRouteToSet = 2;
    public final SharedUIParams sharedUIParams = new SharedUIParams();
    private ArrayList<olc> pendingUpdates = new ArrayList<>();
    private Runnable afterSoundRunnable = new AnonymousClass1();
    private BluetoothProfile.ServiceListener serviceListener = new BluetoothProfile.ServiceListener() {
        {
            VoIPService.this = this;
        }

        @Override
        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            try {
                if (Build.VERSION.SDK_INT < 31) {
                    Iterator<BluetoothDevice> it = bluetoothProfile.getConnectedDevices().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BluetoothDevice next = it.next();
                        if (bluetoothProfile.getConnectionState(next) == 2) {
                            VoIPService.this.currentBluetoothDeviceName = next.getName();
                            break;
                        }
                    }
                }
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(i, bluetoothProfile);
                VoIPService.this.fetchingBluetoothDeviceName = false;
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }

        @Override
        public void onServiceDisconnected(int i) {
        }
    };
    private BroadcastReceiver receiver = new BroadcastReceiver() {
        {
            VoIPService.this = this;
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4 = true;
            int i = 0;
            if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                VoIPService voIPService = VoIPService.this;
                if (intent.getIntExtra("state", 0) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                voIPService.isHeadsetPlugged = z3;
                if (VoIPService.this.isHeadsetPlugged && VoIPService.this.proximityWakelock != null && VoIPService.this.proximityWakelock.isHeld()) {
                    VoIPService.this.proximityWakelock.release();
                }
                if (VoIPService.this.isHeadsetPlugged) {
                    VoipAudioManager voipAudioManager = VoipAudioManager.get();
                    if (voipAudioManager.isSpeakerphoneOn()) {
                        VoIPService.this.previousAudioOutput = 0;
                    } else {
                        boolean isBluetoothOn = voipAudioManager.isBluetoothOn();
                        VoIPService voIPService2 = VoIPService.this;
                        if (isBluetoothOn) {
                            voIPService2.previousAudioOutput = 2;
                        } else {
                            voIPService2.previousAudioOutput = 1;
                        }
                    }
                    VoIPService.this.setAudioOutput(1);
                } else if (VoIPService.this.previousAudioOutput >= 0) {
                    VoIPService voIPService3 = VoIPService.this;
                    voIPService3.setAudioOutput(voIPService3.previousAudioOutput);
                    VoIPService.this.previousAudioOutput = -1;
                }
                VoIPService.this.isProximityNear = false;
                VoIPService.this.updateOutputGainControlState();
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                VoIPService.this.updateNetworkType();
            } else if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                if (z21.a) {
                    ug4.d("bt headset state = " + intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
                }
                VoIPService voIPService4 = VoIPService.this;
                if (intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0) != 2) {
                    z4 = false;
                }
                voIPService4.updateBluetoothHeadsetState(z4);
            } else if ("android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(intent.getAction())) {
                int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
                if (z21.a) {
                    ug4.d("Bluetooth SCO state updated: " + intExtra);
                }
                if (intExtra == 0 && VoIPService.this.isBtHeadsetConnected && (Build.VERSION.SDK_INT < 31 ? !VoIPService.this.btAdapter.isEnabled() || !gyh.d("android.permission.BLUETOOTH_CONNECT") || VoIPService.this.btAdapter.getProfileConnectionState(1) != 2 : VoipAudioManager.get().findBluetoothDevice() == null)) {
                    VoIPService.this.updateBluetoothHeadsetState(false);
                    return;
                }
                VoIPService voIPService5 = VoIPService.this;
                if (intExtra == 2) {
                    z = true;
                } else {
                    z = false;
                }
                voIPService5.bluetoothScoConnecting = z;
                VoIPService voIPService6 = VoIPService.this;
                if (intExtra == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                voIPService6.bluetoothScoActive = z2;
                if (VoIPService.this.bluetoothScoActive) {
                    VoIPService.this.fetchBluetoothDeviceName();
                    if (VoIPService.this.needSwitchToBluetoothAfterScoActivates) {
                        VoIPService.this.needSwitchToBluetoothAfterScoActivates = false;
                        VoipAudioManager voipAudioManager2 = VoipAudioManager.get();
                        voipAudioManager2.setSpeakerphoneOn(false);
                        voipAudioManager2.setBluetoothOn(true);
                    }
                }
                ArrayList arrayList = VoIPService.this.stateListeners;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((StateListener) obj).onAudioSettingsChanged();
                }
            } else if ("android.intent.action.PHONE_STATE".equals(intent.getAction())) {
                if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(intent.getStringExtra("state"))) {
                    VoIPService.this.hangUp();
                }
            } else if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
                if (VoIPService.this.currentState == 15 && VoIPService.this.user != null) {
                    int ringerMode = ((AudioManager) VoIPService.this.getSystemService("audio")).getRingerMode();
                    VoIPService voIPService7 = VoIPService.this;
                    if (ringerMode == 0) {
                        voIPService7.stopRinging();
                    } else if (voIPService7.ringtonePlayer == null) {
                        VoIPService voIPService8 = VoIPService.this;
                        voIPService8.startRingtoneAndVibration(voIPService8.user.id);
                    }
                }
            } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                while (i < VoIPService.this.stateListeners.size()) {
                    ((StateListener) VoIPService.this.stateListeners.get(i)).onScreenOnChange(true);
                    i++;
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                for (int i2 = 0; i2 < VoIPService.this.stateListeners.size(); i2++) {
                    ((StateListener) VoIPService.this.stateListeners.get(i2)).onScreenOnChange(false);
                }
            }
        }
    };
    private final HashMap<String, u3c> waitingFrameParticipant = new HashMap<>();
    private final LruCache<String, ProxyVideoSink> proxyVideoSinkLruCache = new LruCache<String, ProxyVideoSink>(6) {
        {
            VoIPService.this = this;
        }

        @Override
        public void entryRemoved(boolean z, String str, ProxyVideoSink proxyVideoSink, ProxyVideoSink proxyVideoSink2) {
            super.entryRemoved(z, (boolean) str, proxyVideoSink, proxyVideoSink2);
            VoIPService.this.removeIncomingVideoOutput(proxyVideoSink);
        }
    };
    private ProxyVideoSink[] localSink = new ProxyVideoSink[2];
    private ProxyVideoSink[] remoteSink = new ProxyVideoSink[2];
    private ProxyVideoSink[] currentBackgroundSink = new ProxyVideoSink[2];
    private String[] currentBackgroundEndpointId = new String[2];
    private HashMap<String, ProxyVideoSink> remoteSinks = new HashMap<>();
    private final HashMap<String, Integer> broadcastVideoCeilings = new HashMap<>();
    private final Runnable destroyConvertingRunnable = new zmf(this, (byte) 0);

    class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
            VoIPService.this = r1;
        }

        public void lambda$run$0() {
            VoIPService.this.soundPool.release();
        }

        public static void lambda$run$1(AudioManager audioManager) {
            synchronized (VoIPService.sync) {
                if (VoIPService.setModeRunnable != null) {
                    VoIPService.setModeRunnable = null;
                    try {
                        audioManager.setMode(0);
                    } catch (SecurityException e) {
                        if (z21.a) {
                            ug4.e("Error setting audio more to normal", e);
                        }
                    }
                }
            }
        }

        @Override
        public void run() {
            AudioManager audioManager = (AudioManager) VoIPService.this.getSystemService("audio");
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            audioManager.abandonAudioFocus(VoIPService.this);
            audioManager.unregisterMediaButtonEventReceiver(new ComponentName(VoIPService.this, VoIPMediaButtonReceiver.class));
            if (VoIPService.this.audioDeviceCallback != null) {
                audioManager.unregisterAudioDeviceCallback(VoIPService.this.audioDeviceCallback);
            }
            if (VoIPService.this.communicationDeviceListener != null) {
                audioManager.removeOnCommunicationDeviceChangedListener(VoIPService.this.communicationDeviceListener);
                VoIPService.this.communicationDeviceListener = null;
            }
            if (!VoIPService.USE_CONNECTION_SERVICE && VoIPService.sharedInstance == null) {
                if (VoIPService.this.isBtHeadsetConnected) {
                    voipAudioManager.stopBluetooth();
                    voipAudioManager.setBluetoothOn(false);
                    VoIPService.this.bluetoothScoActive = false;
                    VoIPService.this.bluetoothScoConnecting = false;
                }
                voipAudioManager.setSpeakerphoneOn(false);
            }
            Utilities.e.b(new e(this, (byte) 0));
            js3 js3Var = Utilities.e;
            e eVar = new e(audioManager, (byte) 1);
            VoIPService.setModeRunnable = eVar;
            js3Var.b(eVar);
        }
    }

    public class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
            VoIPService.this = r1;
        }

        public void lambda$run$0() {
            if (VoIPService.this.spPlayId == 0) {
                VoIPService voIPService = VoIPService.this;
                voIPService.spPlayId = voIPService.soundPool.play(VoIPService.this.spConnectingId, 1.0f, 1.0f, 0, -1, 1.0f);
            }
            if (VoIPService.this.spPlayId != 0) {
                VoIPService.this.connectingSoundRunnable = null;
            } else {
                nm.i3(this, 100L);
            }
        }

        @Override
        public void run() {
            if (VoIPService.sharedInstance == null) {
                return;
            }
            Utilities.e.b(new e(this, (byte) 2));
        }
    }

    public class AnonymousClass5 implements VideoSink {
        final String val$endpointId;
        final boolean val$screencast;

        public AnonymousClass5(String str, boolean z) {
            VoIPService.this = r1;
            this.val$endpointId = str;
            this.val$screencast = z;
        }

        public void lambda$onFrame$0(String str, VideoSink videoSink, boolean z) {
            u3c u3cVar = (u3c) VoIPService.this.waitingFrameParticipant.remove(str);
            ProxyVideoSink proxyVideoSink = (ProxyVideoSink) VoIPService.this.remoteSinks.get(str);
            if (proxyVideoSink != null && proxyVideoSink.target == videoSink && proxyVideoSink.hasExtras()) {
                proxyVideoSink.setTarget(null);
            } else if (proxyVideoSink != null && proxyVideoSink.target == videoSink) {
                VoIPService.this.proxyVideoSinkLruCache.put(str, proxyVideoSink);
                VoIPService.this.remoteSinks.remove(str);
                proxyVideoSink.setTarget(null);
            }
            if (u3cVar != null) {
                if (z) {
                    u3cVar.hasPresentationFrame = 2;
                } else {
                    u3cVar.hasCameraFrame = 2;
                }
            }
            oe2 oe2Var = VoIPService.this.groupCall;
            if (oe2Var != null) {
                oe2Var.D();
            }
        }

        @Override
        public void onFrame(VideoFrame videoFrame) {
            if (videoFrame != null && videoFrame.getBuffer().getHeight() != 0 && videoFrame.getBuffer().getWidth() != 0) {
                final String str = this.val$endpointId;
                final boolean z = this.val$screencast;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        VoIPService.AnonymousClass5.this.lambda$onFrame$0(str, this, z);
                    }
                });
            }
        }
    }

    public class AnonymousClass6 implements j1a {
        final oe2 val$call;

        public AnonymousClass6(oe2 oe2Var) {
            VoIPService.this = r1;
            this.val$call = oe2Var;
        }

        public void lambda$onRejoinRequested$1(oe2 oe2Var) {
            VoIPService voIPService = VoIPService.this;
            if (voIPService.groupCall == oe2Var) {
                voIPService.rtmpStreamRejoining = true;
                VoIPService.this.createGroupInstance(0, false, true);
            }
        }

        public void lambda$onStreamChannels$0(oe2 oe2Var, ArrayList arrayList) {
            if (VoIPService.this.groupCall == oe2Var && !oe2Var.B && !arrayList.isEmpty()) {
                oe2Var.g(arrayList);
                oe2Var.B = true;
            }
        }

        @Override
        public void onRejoinRequested() {
            final oe2 oe2Var = this.val$call;
            nm.h3(new Runnable() {
                @Override
                public final void run() {
                    VoIPService.AnonymousClass6.this.lambda$onRejoinRequested$1(oe2Var);
                }
            });
        }

        @Override
        public void onStreamChannels(final ArrayList<z3c> arrayList) {
            final oe2 oe2Var = this.val$call;
            nm.h3(new Runnable() {
                @Override
                public final void run() {
                    VoIPService.AnonymousClass6.this.lambda$onStreamChannels$0(oe2Var, arrayList);
                }
            });
        }
    }

    public class CallConnection extends Connection {
        public CallConnection() {
            VoIPService.this = r1;
            setConnectionProperties(128);
            setAudioModeIsVoip(true);
        }

        @Override
        public void onAnswer() {
            VoIPService.this.acceptIncomingCallFromNotification();
        }

        @Override
        public void onCallAudioStateChanged(CallAudioState callAudioState) {
            if (z21.a) {
                ug4.b("ConnectionService call audio state changed: " + callAudioState);
            }
            ArrayList arrayList = VoIPService.this.stateListeners;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((StateListener) obj).onAudioSettingsChanged();
            }
        }

        @Override
        public void onCallEvent(String str, Bundle bundle) {
            super.onCallEvent(str, bundle);
            if (z21.a) {
                ug4.b("ConnectionService onCallEvent " + str);
            }
        }

        @Override
        public void onDisconnect() {
            if (z21.a) {
                ug4.b("ConnectionService onDisconnect");
            }
            setDisconnected(new DisconnectCause(2));
            destroy();
            VoIPService.this.systemCallConnection = null;
            VoIPService.this.hangUp();
        }

        @Override
        public void onReject() {
            VoIPService.this.needPlayEndSound = false;
            VoIPService.this.declineIncomingCall(1, null);
        }

        @Override
        public void onShowIncomingCallUi() {
            VoIPService.this.startRinging();
        }

        @Override
        public void onSilence() {
            if (z21.a) {
                ug4.b("onSlience");
            }
            VoIPService.this.stopRinging();
        }

        @Override
        public void onStateChanged(int i) {
            super.onStateChanged(i);
            if (z21.a) {
                ug4.b("ConnectionService onStateChanged " + Connection.stateToString(i));
            }
            if (i == 4) {
                jx2.r(VoIPService.this.currentAccount).h();
                VoIPService.this.didDeleteConnectionServiceContact = true;
            }
        }
    }

    public static class ProxyVideoSink implements VideoSink {
        private VideoSink background;
        private final ArrayList<VideoSink> extras = new ArrayList<>(1);
        private long nativeInstance;
        private VideoSink target;

        private static void setParentSink(VideoSink videoSink, VideoSink videoSink2) {
            if (videoSink instanceof ble) {
                ((ble) videoSink).setParentSink(videoSink2);
            }
        }

        public synchronized void addExtra(VideoSink videoSink) {
            if (!this.extras.contains(videoSink)) {
                this.extras.add(videoSink);
            }
        }

        public synchronized boolean hasExtras() {
            return !this.extras.isEmpty();
        }

        public synchronized boolean isUnused() {
            boolean z;
            if (this.target == null && this.background == null) {
                if (this.extras.isEmpty()) {
                    z = true;
                }
            }
            z = false;
            return z;
        }

        @Override
        public synchronized void onFrame(VideoFrame videoFrame) {
            VideoSink videoSink = this.target;
            if (videoSink != null) {
                videoSink.onFrame(videoFrame);
            }
            VideoSink videoSink2 = this.background;
            if (videoSink2 != null) {
                videoSink2.onFrame(videoFrame);
            }
            for (int i = 0; i < this.extras.size(); i++) {
                this.extras.get(i).onFrame(videoFrame);
            }
        }

        public synchronized void removeBackground(VideoSink videoSink) {
            if (this.background == videoSink) {
                this.background = null;
            }
        }

        public synchronized void removeExtra(VideoSink videoSink) {
            this.extras.remove(videoSink);
        }

        public synchronized void removeTarget(VideoSink videoSink) {
            if (this.target == videoSink) {
                this.target = null;
            }
        }

        public synchronized void setBackground(VideoSink videoSink) {
            VideoSink videoSink2 = this.background;
            if (videoSink2 != null) {
                setParentSink(videoSink2, null);
            }
            this.background = videoSink;
            if (videoSink != null) {
                setParentSink(videoSink, this);
            }
        }

        public synchronized void setTarget(VideoSink videoSink) {
            VideoSink videoSink2 = this.target;
            if (videoSink2 != videoSink) {
                if (videoSink2 != null) {
                    setParentSink(videoSink2, null);
                }
                this.target = videoSink;
                if (videoSink != null) {
                    setParentSink(videoSink, this);
                }
            }
        }

        public synchronized void swap() {
            VideoSink videoSink;
            if (this.target != null && (videoSink = this.background) != null) {
                this.target = videoSink;
                this.background = null;
            }
        }
    }

    public static class RequestedParticipant {
        public int audioSsrc;
        public u3c participant;
        public long userId;

        public RequestedParticipant(u3c u3cVar, int i) {
            long n;
            this.participant = u3cVar;
            this.audioSsrc = i;
            if (u3cVar == null) {
                n = 0;
            } else {
                n = gj3.n(u3cVar.peer);
            }
            this.userId = n;
        }
    }

    public static class SharedUIParams {
        public boolean cameraAlertWasShowed;
        public boolean tapToVideoTooltipWasShowed;
        public boolean wasVideoCall;
    }

    public interface StateListener {
        void onAudioSettingsChanged();

        void onCameraFirstFrameAvailable();

        void onCameraSwitch(boolean z);

        void onMediaStateUpdated(int i, int i2);

        void onScreenOnChange(boolean z);

        void onSignalBarsCountChanged(int i);

        void onStateChanged(int i);

        void onVideoAvailableChange(boolean z);
    }

    public void acceptIncomingCallFromNotification() {
        showNotification();
        if (checkSelfPermission("android.permission.RECORD_AUDIO") == 0 && (!this.privateCall.video || checkSelfPermission("android.permission.CAMERA") == 0)) {
            acceptIncomingCall();
            try {
                PendingIntent.getActivity(this, 0, new Intent(this, getUIActivityClass()).setAction("voip"), 33554432).send();
                return;
            } catch (Exception e) {
                if (z21.a) {
                    ug4.e("Error starting incall activity", e);
                    return;
                }
                return;
            }
        }
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, VoIPPermissionActivity.class).addFlags(268435456), 1107296256).send();
        } catch (Exception e2) {
            if (z21.a) {
                ug4.e("Error starting permission activity", e2);
            }
        }
    }

    private void acknowledgeCall(boolean z) {
        olc olcVar = this.privateCall;
        if (olcVar == null) {
            if (z21.a) {
                ug4.l("Call is null, wtf");
            }
            stopSelf();
        } else if (olcVar instanceof ylc) {
            if (z21.a) {
                ug4.l("Call " + this.privateCall.id + " was discarded before the service started, stopping");
            }
            stopSelf();
        } else if (n6i.b() && !n6i.a() && ((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (z21.a) {
                ug4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
            }
            stopSelf();
        } else {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            olc olcVar2 = this.privateCall;
            tLObject.id = olcVar2.id;
            tLObject.access_hash = olcVar2.access_hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new la1(this, z, (byte) 12), 65536);
        }
    }

    private PhoneAccountHandle addAccountToTelecomManager() {
        k2d f = t9f.h(this.currentAccount).f();
        PhoneAccountHandle phoneAccountHandle = new PhoneAccountHandle(new ComponentName(this, TelegramConnectionService.class), String.valueOf(f.id));
        ((TelecomManager) getSystemService("telecom")).registerPhoneAccount(new PhoneAccount.Builder(phoneAccountHandle, jx2.m(0, f.first_name, f.last_name)).setCapabilities(2048).setIcon(Icon.createWithResource(this, 2131231317)).setHighlightColor(-13851168).addSupportedUriScheme("sip").build());
        return phoneAccountHandle;
    }

    private long addIncomingVideoOutput(String str, v3c v3cVar, ProxyVideoSink proxyVideoSink, long j) {
        if ("unified".equals(str) && isRtmpStreamCall() && getRtmpStreamPlayer() != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.rtmpStreamVideoSinks.a;
            if (proxyVideoSink != null && !copyOnWriteArrayList.contains(proxyVideoSink)) {
                copyOnWriteArrayList.add(proxyVideoSink);
                return Long.MIN_VALUE;
            }
            return Long.MIN_VALUE;
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            return 0L;
        }
        long addIncomingVideoOutput = nativeInstance.addIncomingVideoOutput(1, str, createSsrcGroups(v3cVar), proxyVideoSink, j);
        nm.h3(new emf(this, (byte) 17));
        return addIncomingVideoOutput;
    }

    private void attachSignalingTarget(NativeInstance nativeInstance, long j) {
        synchronized (this.signalingLock) {
            this.signalingTarget = nativeInstance;
            this.signalingTargetCallId = j;
            int size = this.pendingSignalingData.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                nzc nzcVar = this.pendingSignalingData.get(i2);
                if (nzcVar.phone_call_id == j) {
                    nativeInstance.onSignalingDataReceive(nzcVar.data);
                    i++;
                }
            }
            if (z21.a && !this.pendingSignalingData.isEmpty()) {
                ug4.b("delivered " + i + " of " + this.pendingSignalingData.size() + " signaling packets received before the call instance existed");
            }
            this.pendingSignalingData.clear();
        }
    }

    private void broadcastUnknownParticipants(long j, int[] iArr) {
        u3c u3cVar;
        if (this.groupCall != null && this.tgVoip[0] != null) {
            long selfId = getSelfId();
            int length = iArr.length;
            ArrayList arrayList = null;
            for (int i = 0; i < length; i++) {
                u3c u3cVar2 = (u3c) this.groupCall.p.get(iArr[i]);
                if (u3cVar2 == null && (u3cVar2 = (u3c) this.groupCall.q.get(iArr[i])) == null) {
                    u3cVar2 = (u3c) this.groupCall.r.get(iArr[i]);
                }
                if (u3cVar2 != null && dc7.G1(u3cVar2.peer) != selfId && u3cVar2.source != 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(new RequestedParticipant(u3cVar2, iArr[i]));
                }
            }
            if (arrayList != null) {
                this.tgVoip[0].onMediaDescriptionAvailable(j, (RequestedParticipant[]) arrayList.toArray(new RequestedParticipant[0]));
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    RequestedParticipant requestedParticipant = (RequestedParticipant) arrayList.get(i2);
                    boolean z = requestedParticipant.participant.muted_by_you;
                    NativeInstance[] nativeInstanceArr = this.tgVoip;
                    if (z) {
                        nativeInstanceArr[0].setVolume(requestedParticipant.audioSsrc, 0.0d);
                    } else {
                        nativeInstanceArr[0].setVolume(requestedParticipant.audioSsrc, qe2.H(u3cVar) / 10000.0d);
                    }
                }
            }
        }
    }

    private void callEnded() {
        long j;
        if (z21.a) {
            ug4.b("Call " + getCallID() + " ended");
        }
        this.isCallEnded = true;
        if (this.groupCall != null && (!this.playedConnectedSound || this.onDestroyRunnable != null)) {
            this.needPlayEndSound = false;
        }
        nm.h3(new emf(this, (byte) 10));
        Utilities.e.b(new emf(this, (byte) 11));
        Runnable runnable = this.connectingSoundRunnable;
        if (runnable != null) {
            nm.r(runnable);
            this.connectingSoundRunnable = null;
        }
        int i = 700;
        if (this.needPlayEndSound) {
            this.playingSound = true;
            if (this.groupCall == null) {
                Utilities.e.b(new emf(this, (byte) 12));
            } else {
                Utilities.e.c(new emf(this, (byte) 14), 100L);
                i = 500;
            }
            nm.i3(this.afterSoundRunnable, i);
        }
        Runnable runnable2 = this.timeoutRunnable;
        if (runnable2 != null) {
            nm.r(runnable2);
            this.timeoutRunnable = null;
        }
        if (this.needPlayEndSound) {
            j = i;
        } else {
            j = 0;
        }
        endConnectionServiceCall(j);
        stopSelf();
    }

    private void callFailed(String str) {
        CallConnection callConnection;
        long j;
        if (this.privateCall != null) {
            if (z21.a) {
                ug4.b("Discarding failed call");
            }
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            olc olcVar = this.privateCall;
            tLObject.access_hash = olcVar.access_hash;
            tLObject.id = olcVar.id;
            tLMethod.duration = (int) (getCallDuration() / 1000);
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                j = nativeInstance.getPreferredRelayId();
            } else {
                j = 0;
            }
            tLMethod.connection_id = j;
            tLMethod.reason = new rlc((byte) 0);
            ug4.d("discardCall " + tLMethod.reason);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new bg1((byte) 15));
        }
        try {
            throw new Exception("Call " + getCallID() + " failed with error: " + str);
        } catch (Exception e) {
            ug4.g(e, true);
            this.lastError = str;
            nm.h3(new emf(this, (byte) 7));
            if (TextUtils.equals(str, "ERROR_LOCALIZED") && this.soundPool != null) {
                this.playingSound = true;
                Utilities.e.b(new emf(this, (byte) 8));
                nm.i3(this.afterSoundRunnable, 1000L);
            }
            if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null) {
                callConnection.setDisconnected(new DisconnectCause(1));
                this.systemCallConnection.destroy();
                this.systemCallConnection = null;
            }
            stopSelf();
        }
    }

    private void cancelGroupCheckShortPoll() {
        int[] iArr = this.mySource;
        if (iArr[1] == 0 && iArr[0] == 0) {
            if (this.checkRequestId != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.checkRequestId, false);
                this.checkRequestId = 0;
            }
            Runnable runnable = this.shortPollRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.shortPollRunnable = null;
            }
        }
    }

    private void checkIsNear(boolean z) {
        if (z != this.isProximityNear) {
            if (z21.a) {
                ug4.b("proximity " + z);
            }
            this.isProximityNear = z;
            try {
                PowerManager.WakeLock wakeLock = this.proximityWakelock;
                if (z) {
                    wakeLock.acquire();
                } else {
                    wakeLock.release(1);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public void checkUpdateBluetoothHeadset() {
        BluetoothAdapter bluetoothAdapter;
        boolean z;
        boolean z2;
        boolean z3;
        if (!USE_CONNECTION_SERVICE && (bluetoothAdapter = this.btAdapter) != null && bluetoothAdapter.isEnabled()) {
            try {
                MediaRouter mediaRouter = (MediaRouter) getSystemService("media_router");
                AudioManager audioManager = (AudioManager) getSystemService("audio");
                int i = Build.VERSION.SDK_INT;
                int i2 = 0;
                if (i >= 31) {
                    AudioDeviceInfo findBluetoothDevice = VoipAudioManager.get().findBluetoothDevice();
                    if (findBluetoothDevice != null) {
                        this.currentBluetoothDeviceName = findBluetoothDevice.getProductName().toString();
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    updateBluetoothHeadsetState(z3);
                    ArrayList<StateListener> arrayList = this.stateListeners;
                    int size = arrayList.size();
                    while (i2 < size) {
                        StateListener stateListener = arrayList.get(i2);
                        i2++;
                        stateListener.onAudioSettingsChanged();
                    }
                } else if (i < 24) {
                    if (this.btAdapter.getProfileConnectionState(1) == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    updateBluetoothHeadsetState(z2);
                    ArrayList<StateListener> arrayList2 = this.stateListeners;
                    int size2 = arrayList2.size();
                    while (i2 < size2) {
                        StateListener stateListener2 = arrayList2.get(i2);
                        i2++;
                        stateListener2.onAudioSettingsChanged();
                    }
                } else {
                    MediaRouter.RouteInfo selectedRoute = mediaRouter.getSelectedRoute(1);
                    if (gyh.d("android.permission.BLUETOOTH_CONNECT") && selectedRoute.getDeviceType() == 3) {
                        if (this.btAdapter.getProfileConnectionState(1) == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        updateBluetoothHeadsetState(z);
                        ArrayList<StateListener> arrayList3 = this.stateListeners;
                        int size3 = arrayList3.size();
                        while (i2 < size3) {
                            StateListener stateListener3 = arrayList3.get(i2);
                            i2++;
                            stateListener3.onAudioSettingsChanged();
                        }
                        return;
                    }
                    updateBluetoothHeadsetState(audioManager.isBluetoothA2dpOn());
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
    }

    public static int compareLibraryVersions(String str, String str2) {
        String[] split;
        String[] split2;
        int i;
        int i2;
        if (str == null) {
            split = new String[0];
        } else {
            split = str.split("\\.");
        }
        if (str2 == null) {
            split2 = new String[0];
        } else {
            split2 = str2.split("\\.");
        }
        int max = Math.max(split.length, split2.length);
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 < split.length) {
                i = Utilities.A(split[i3]).intValue();
            } else {
                i = 0;
            }
            if (i3 < split2.length) {
                i2 = Utilities.A(split2[i3]).intValue();
            } else {
                i2 = 0;
            }
            if (i != i2) {
                return Integer.compare(i, i2);
            }
        }
        return 0;
    }

    private void configureDeviceForCall() {
        int i;
        if (z21.a) {
            h50.q(this.audioRouteToSet, new StringBuilder("configureDeviceForCall, route to set = "));
        }
        if (hasRtmpStream()) {
            i = 1;
        } else {
            i = 2;
        }
        CallAudioDevice.setPlayoutUsage(i);
        this.needPlayEndSound = true;
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        if (!USE_CONNECTION_SERVICE) {
            Utilities.e.b(new ymf(this, audioManager, (byte) 1));
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            try {
                this.proximityWakelock = ((PowerManager) getSystemService("power")).newWakeLock(32, "telegram-voip-prx");
                sensorManager.registerListener(this, defaultSensor, 3);
            } catch (Exception e) {
                if (z21.a) {
                    ug4.e("Error initializing proximity sensor", e);
                }
            }
        }
    }

    private int convertDataSavingMode(int i) {
        if (i != 3) {
            return i;
        }
        return org.telegram.messenger.a.s() ? 1 : 0;
    }

    public static String convertStreamToString(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
                sb.append("\n");
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    private void createFirstGroupInstance() {
        if (isRtmpStreamCall()) {
            createGroupInstance(0, false, true);
        } else {
            OpusDred.whenReadyForGroupCall(this.currentAccount, new emf(this, (byte) 24));
        }
    }

    public void createGroupInstance(int i, boolean z, boolean z2) {
        boolean z3;
        String str;
        boolean z4;
        boolean z5;
        boolean z6;
        int mode;
        OpusDred.GroupSettings forGroupCall;
        r3c r3cVar;
        if (z) {
            this.mySource[i] = 0;
            if (i == 0) {
                this.switchingAccount = z;
            }
        }
        cancelGroupCheckShortPoll();
        if (i == 0) {
            this.wasConnected = false;
            if (this.tgVoip[i] == null && isRtmpStreamCall()) {
                int nextInt = (Utilities.b.nextInt() & Integer.MAX_VALUE) | 1;
                startGroupCall(nextInt, sh4.p(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": ", ", \"ssrc-groups\": []}"), true);
                return;
            }
        } else if (!this.wasConnected) {
            this.reconnectScreenCapture = true;
            return;
        }
        if (this.tgVoip[i] == null) {
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                str = String.valueOf(oe2Var.b.id);
            } else {
                y6c y6cVar = this.joinConference;
                if (y6cVar instanceof b7c) {
                    str = y6cVar.slug;
                } else if (y6cVar instanceof z6c) {
                    str = String.valueOf(y6cVar.id);
                } else {
                    str = "0";
                }
            }
            boolean[] zArr = {z2};
            boolean z7 = z21.a;
            String d = ulf.d("voip_" + i + "_" + str);
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            long j = this.captureDevice[i];
            if (i == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i == 0 && apa.E0) {
                z5 = true;
            } else {
                z5 = false;
            }
            tg tgVar = new tg(this, i, zArr, (byte) 21);
            xmf xmfVar = new xmf(this, i);
            xmf xmfVar2 = new xmf(this, i);
            if (this.conference != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            oe2 oe2Var2 = this.groupCall;
            if (oe2Var2 != null && (r3cVar = oe2Var2.b) != null && r3cVar.rtmp_stream) {
                mode = CallAudioDevice.getMediaMode();
            } else {
                mode = CallAudioDevice.getMode(this.currentAccount);
            }
            int i2 = mode;
            boolean isReference = GroupCallEngine.isReference(this.currentAccount);
            if (i == 1) {
                forGroupCall = OpusDred.GroupSettings.NONE;
            } else {
                forGroupCall = OpusDred.forGroupCall(this.currentAccount);
            }
            nativeInstanceArr[i] = NativeInstance.makeGroup(d, j, z4, z5, tgVar, xmfVar, xmfVar2, z6, i2, isReference, forGroupCall);
            this.tgVoip[i].setOnStateUpdatedListener(new xmf(this, i));
            if (i == 0) {
                this.tgVoip[i].setBroadcastStateCallback(new omf(this));
            }
            z3 = true;
        } else {
            z3 = false;
        }
        this.tgVoip[i].resetGroupInstance(!z3, false);
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null && conferenceCall.getCallId() != -1) {
            this.tgVoip[i].setConferenceCallId(this.conference.getCallId());
        }
        if (i == 0) {
            dispatchStateChanged(1);
        }
    }

    private NativeInstance.SsrcGroup[] createSsrcGroups(v3c v3cVar) {
        if (v3cVar.source_groups.isEmpty()) {
            return null;
        }
        int size = v3cVar.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            w3c w3cVar = v3cVar.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = w3cVar.semantics;
            ssrcGroup.ssrcs = new int[w3cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = w3cVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    public void destroyConverting() {
        nm.r(this.destroyConvertingRunnable);
        if (this.convertingVoip != null) {
            ug4.e("destroyConverting!!", new Exception());
            this.callStartTime = 0L;
            ubb c = ubb.c(this.currentAccount);
            int statsNetworkType = getStatsNetworkType();
            int[] iArr = c.n;
            iArr[statsNetworkType] = iArr[statsNetworkType] + (((int) (getCallDuration() / 1000)) % 5);
            c.m();
            onTgVoipPreStop();
            Instance.FinalState stop = this.convertingVoip.stop();
            updateTrafficStats(this.convertingVoip, stop.trafficStats);
            onTgVoipStop(stop);
            Instance.destroyInstance();
            this.convertingVoip = null;
            for (int i = 0; i < this.stateListeners.size(); i++) {
                this.stateListeners.get(i).onStateChanged(getCallState());
            }
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.setMuteMicrophone(this.micMute);
            }
        }
    }

    private void detachSignalingTarget() {
        synchronized (this.signalingLock) {
            this.signalingTarget = null;
            this.signalingTargetCallId = 0L;
            this.pendingSignalingData.clear();
        }
    }

    private void dispatchStateChanged(int i) {
        CallConnection callConnection;
        if (z21.a) {
            ug4.b("== Call " + getCallID() + " state changed to " + i + " ==");
        }
        this.currentState = i;
        if (i == 3) {
            destroyConverting();
        }
        if (USE_CONNECTION_SERVICE && i == 3 && (callConnection = this.systemCallConnection) != null) {
            callConnection.setActive();
        }
        for (int i2 = 0; i2 < this.stateListeners.size(); i2++) {
            this.stateListeners.get(i2).onStateChanged(i);
        }
    }

    private void endConnectionServiceCall(long j) {
        if (USE_CONNECTION_SERVICE) {
            emf emfVar = new emf(this, (byte) 0);
            if (j > 0) {
                nm.i3(emfVar, j);
            } else {
                emfVar.run();
            }
        }
    }

    public void fetchBluetoothDeviceName() {
        if (this.fetchingBluetoothDeviceName) {
            return;
        }
        try {
            this.currentBluetoothDeviceName = null;
            this.fetchingBluetoothDeviceName = true;
            BluetoothAdapter.getDefaultAdapter().getProfileProxy(this, this.serviceListener, 1);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    private NetworkInfo getActiveNetworkInfo() {
        return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
    }

    private static int getCurrentForegroundType(ContextWrapper contextWrapper, boolean z) {
        int i;
        if (Build.VERSION.SDK_INT < 29) {
            return 226;
        }
        if (contextWrapper.checkSelfPermission("android.permission.CAMERA") == 0) {
            i = 64;
        } else {
            i = 0;
        }
        if (contextWrapper.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            i |= 128;
        }
        if (z) {
            i |= 32;
        }
        return i | 2;
    }

    private String[] getEmoji() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.authKey);
            byteArrayOutputStream.write(this.g_a);
        } catch (IOException unused) {
        }
        return EncryptionKeyEmojifier.emojifyForCall(Utilities.o(byteArrayOutputStream.size(), byteArrayOutputStream.toByteArray(), 0));
    }

    private int getNetworkType() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        this.lastNetInfo = activeNetworkInfo;
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                        return 1;
                    case 2:
                    case 7:
                        return 2;
                    case 3:
                    case 5:
                        return 3;
                    case 4:
                    case 11:
                    case 14:
                    default:
                        return 11;
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 15:
                        return 4;
                    case 13:
                        return 5;
                }
            } else if (type != 1) {
                if (type == 9) {
                    return 7;
                }
                return 0;
            } else {
                return 6;
            }
        }
        return 0;
    }

    public static Bitmap getRoundAvatarBitmap(Context context, int i, TLObject tLObject) {
        sd0 sd0Var;
        TLRPC.ChatPhoto chatPhoto;
        Bitmap bitmap = null;
        try {
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                    BitmapDrawable y = zt5.z().y(k2dVar.photo.photo_small);
                    if (y != null) {
                        bitmap = y.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inMutable = true;
                        pg4.I(i);
                        bitmap = BitmapFactory.decodeFile(pg4.M(k2dVar.photo.photo_small, null, true, true).toString(), options);
                    }
                }
            } else {
                bxb bxbVar = (bxb) tLObject;
                if (bxbVar != null && (chatPhoto = bxbVar.photo) != null && chatPhoto.photo_small != null) {
                    BitmapDrawable y2 = zt5.z().y(bxbVar.photo.photo_small);
                    if (y2 != null) {
                        bitmap = y2.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
                    } else {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inMutable = true;
                        pg4.I(i);
                        bitmap = BitmapFactory.decodeFile(pg4.M(bxbVar.photo.photo_small, null, true, true).toString(), options2);
                    }
                }
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (bitmap == null) {
            yle.Q(context);
            if (tLObject instanceof k2d) {
                sd0Var = new sd0(0, (k2d) tLObject);
            } else {
                sd0Var = new sd0((bxb) tLObject);
            }
            bitmap = Bitmap.createBitmap(nm.M(42.0f), nm.M(42.0f), Bitmap.Config.ARGB_8888);
            sd0Var.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            sd0Var.draw(new Canvas(bitmap));
        }
        Canvas canvas = new Canvas(bitmap);
        Path path = new Path();
        path.addCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, Path.Direction.CW);
        path.toggleInverseFillType();
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(path, paint);
        return bitmap;
    }

    private p1a getRtmpStreamPlayer() {
        if (this.rtmpStreamPlayer == null && isRtmpStreamCall()) {
            oe2 oe2Var = this.groupCall;
            p1a p1aVar = new p1a(this.currentAccount, oe2Var.h(oe2Var.a), getStreamDatacenterId(), new AnonymousClass6(oe2Var));
            this.rtmpStreamPlayer = p1aVar;
            p1aVar.k(org.telegram.messenger.a.o());
            q1a q1aVar = new q1a();
            this.rtmpStreamVideoSinks = q1aVar;
            this.rtmpStreamPlayer.l(q1aVar, null);
        }
        return this.rtmpStreamPlayer;
    }

    public static VoIPService getSharedInstance() {
        return sharedInstance;
    }

    public static VoIPServiceState getSharedState() {
        VoIPService voIPService = sharedInstance;
        if (voIPService != null) {
            return voIPService;
        }
        VoIPGroupNotification.State state = VoIPGroupNotification.currentState;
        if (state != null) {
            return state;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return VoIPPreNotificationService.getState();
        }
        return null;
    }

    public int getStatsNetworkType() {
        NetworkInfo networkInfo = this.lastNetInfo;
        if (networkInfo != null && networkInfo.getType() == 0) {
            if (this.lastNetInfo.isRoaming()) {
                return 2;
            }
            return 0;
        }
        return 1;
    }

    private int getStreamDatacenterId() {
        r3c r3cVar;
        int i;
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null && (r3cVar = oe2Var.b) != null && (r3cVar.flags & 16) != 0 && (i = r3cVar.stream_dc_id) != 0) {
            return i;
        }
        return Integer.MAX_VALUE;
    }

    public static String getStringFromFile(String str) {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        String convertStreamToString = convertStreamToString(fileInputStream);
        fileInputStream.close();
        return convertStreamToString;
    }

    private Class<? extends Activity> getUIActivityClass() {
        return LaunchActivity.class;
    }

    public static boolean hasRtmpStream() {
        if (getSharedInstance() != null && getSharedInstance().groupCall != null && getSharedInstance().groupCall.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    private void initializeAccountRelatedThings() {
        updateServerConfig();
        ex7.f(this.currentAccount).a(this, ex7.J2);
        ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
    }

    private void initiateActualEncryptedCall() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPService.initiateActualEncryptedCall():void");
    }

    public static boolean isAnyKindOfCallActive() {
        if (getSharedInstance() == null || getSharedInstance().getCallState() == 15) {
            return false;
        }
        return true;
    }

    private static boolean isDeviceCompatibleWithConnectionServiceAPI() {
        return false;
    }

    private boolean isFinished() {
        int i = this.currentState;
        if (i != 11 && i != 4) {
            return false;
        }
        return true;
    }

    private boolean isRinging() {
        if (this.currentState == 15) {
            return true;
        }
        return false;
    }

    private boolean isRtmpStreamCall() {
        r3c r3cVar;
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null && (r3cVar = oe2Var.b) != null && r3cVar.rtmp_stream) {
            return true;
        }
        return false;
    }

    public void lambda$acceptIncomingCall$100(cn7 cn7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            udd uddVar = (udd) tLObject;
            if (tLObject instanceof vdd) {
                byte[] bArr = uddVar.p;
                int i = uddVar.g;
                Pattern pattern = Utilities.a;
                if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                    if (z21.a) {
                        ug4.d("stopping VoIP service, bad prime");
                    }
                    callFailed();
                    return;
                }
                byte[] bArr2 = uddVar.p;
                cn7Var.K();
                cn7Var.y = bArr2;
                int i2 = uddVar.g;
                cn7Var.K();
                cn7Var.H = i2;
                int i3 = uddVar.version;
                cn7Var.K();
                cn7Var.x = i3;
                cn7 c0 = cn7.c0(this.currentAccount);
                cn7Var.K();
                int i4 = cn7Var.x;
                cn7Var.K();
                int i5 = cn7Var.H;
                cn7Var.K();
                c0.a.b(new kr1(c0, i4, i5, cn7Var.y, (byte) 10));
            }
            byte[] bArr3 = new byte[256];
            for (int i6 = 0; i6 < 256; i6++) {
                bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ uddVar.random[i6]);
            }
            if (this.privateCall == null) {
                if (z21.a) {
                    ug4.d("call is null");
                }
                callFailed();
                return;
            }
            this.a_or_b = bArr3;
            cn7Var.K();
            BigInteger valueOf = BigInteger.valueOf(cn7Var.H);
            cn7Var.K();
            BigInteger modPow = valueOf.modPow(new BigInteger(1, bArr3), new BigInteger(1, cn7Var.y));
            this.g_a_hash = this.privateCall.g_a_hash;
            byte[] byteArray = modPow.toByteArray();
            if (byteArray.length > 256) {
                byte[] bArr4 = new byte[256];
                System.arraycopy(byteArray, 1, bArr4, 0, 256);
                byteArray = bArr4;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.g_b = byteArray;
            ?? tLObject2 = new TLObject();
            tLMethod.peer = tLObject2;
            olc olcVar = this.privateCall;
            tLObject2.id = olcVar.id;
            tLObject2.access_hash = olcVar.access_hash;
            ulc ulcVar = new ulc();
            tLMethod.protocol = ulcVar;
            ulcVar.udp_reflector = true;
            ulcVar.udp_p2p = true;
            ulcVar.min_layer = 65;
            ulcVar.max_layer = Instance.getConnectionMaxLayer();
            Collections.addAll(tLMethod.protocol.library_versions, NativeInstance.getAllVersions());
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 2), 65536);
            return;
        }
        callFailed();
    }

    public static void lambda$acceptIncomingCall$97() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    public void lambda$acceptIncomingCall$98(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error == null) {
            if (z21.a) {
                ug4.l("accept call ok! " + tLObject);
            }
            olc olcVar = ((ojd) tLObject).phone_call;
            this.privateCall = olcVar;
            if (olcVar instanceof ylc) {
                onCallUpdated(olcVar);
                return;
            }
            return;
        }
        if (z21.a) {
            ug4.d("Error on phone.acceptCall: " + tL_error);
        }
        callFailed();
    }

    public void lambda$acceptIncomingCall$99(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new kmf(this, tL_error, tLObject, (byte) 0));
    }

    public void lambda$acknowledgeCall$12(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (sharedInstance != null) {
            if (z21.a) {
                ug4.l("receivedCall response = " + tLObject);
            }
            if (tL_error != null) {
                if (z21.a) {
                    ug4.d("error on receivedCall: " + tL_error);
                }
                stopSelf();
                return;
            }
            if (USE_CONNECTION_SERVICE) {
                jx2 r = jx2.r(this.currentAccount);
                k2d k2dVar = this.user;
                r.g(k2dVar.id, k2dVar.first_name, k2dVar.last_name);
                ((TelecomManager) getSystemService("telecom")).addNewIncomingCall(addAccountToTelecomManager(), y69.i(1, "call_type"));
            }
            if (z) {
                startRinging();
            }
        }
    }

    public void lambda$acknowledgeCall$13(boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new pj7((Object) this, tLObject, (Object) tL_error, z, (byte) 20));
    }

    public void lambda$callEnded$120() {
        dispatchStateChanged(11);
    }

    public void lambda$callEnded$121() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
            this.spPlayId = 0;
        }
    }

    public void lambda$callEnded$122() {
        this.soundPool.play(this.spEndId, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public void lambda$callEnded$123() {
        this.soundPool.play(this.spVoiceChatEndId, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public static void lambda$callFailed$111(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("error on phone.discardCall: " + tL_error);
            }
        } else if (z21.a) {
            ug4.b("phone.discardCall " + tLObject);
        }
    }

    public void lambda$callFailed$112() {
        dispatchStateChanged(4);
    }

    public void lambda$callFailed$113() {
        this.soundPool.play(this.spFailedID, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public static void lambda$configureDeviceForCall$107() {
        if (!MediaController.x().G()) {
            MediaController.x().P(MediaController.x().y0, true);
        }
    }

    public void lambda$configureDeviceForCall$108(AudioManager audioManager) {
        boolean z;
        if (audioManager.requestAudioFocus(this, 0, 2) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.hasAudioFocus = z;
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        if (isBluetoothHeadsetConnected() && hasEarpiece()) {
            int i = this.audioRouteToSet;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        if (!this.bluetoothScoActive) {
                            this.needSwitchToBluetoothAfterScoActivates = true;
                            try {
                                voipAudioManager.startBluetooth();
                            } catch (Throwable th) {
                                ug4.g(th, true);
                            }
                        } else {
                            voipAudioManager.setBluetoothOn(true);
                            voipAudioManager.setSpeakerphoneOn(false);
                        }
                    }
                } else {
                    voipAudioManager.setBluetoothOn(false);
                    voipAudioManager.setSpeakerphoneOn(true);
                }
            } else {
                voipAudioManager.setBluetoothOn(false);
                voipAudioManager.setSpeakerphoneOn(false);
            }
        } else {
            boolean isBluetoothHeadsetConnected = isBluetoothHeadsetConnected();
            boolean z2 = this.speakerphoneStateToSet;
            if (isBluetoothHeadsetConnected) {
                voipAudioManager.setBluetoothOn(z2);
            } else {
                voipAudioManager.setSpeakerphoneOn(z2);
                if (this.speakerphoneStateToSet) {
                    this.audioRouteToSet = 1;
                } else {
                    this.audioRouteToSet = 0;
                }
                SensorEvent sensorEvent = this.lastSensorEvent;
                if (sensorEvent != null) {
                    onSensorChanged(sensorEvent);
                }
            }
        }
        updateOutputGainControlState();
        this.audioConfigured = true;
    }

    public void lambda$configureDeviceForCall$109(AudioManager audioManager) {
        try {
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (hasRtmpStream()) {
            audioManager.setMode(0);
            VoipAudioManager.get().setBluetoothOn(false);
            nm.h3(new uua((byte) 22));
            return;
        }
        audioManager.setMode(3);
        nm.h3(new ymf(this, audioManager, (byte) 0));
    }

    public void lambda$convertToConferenceCall$33() {
        startConferenceGroupCall(true, 0, null, false);
    }

    public void lambda$createFirstGroupInstance$69() {
        int i;
        if (sharedInstance == this && this.tgVoip[0] == null && (i = this.currentState) != 11 && i != 10) {
            createGroupInstance(0, false, true);
        }
    }

    public void lambda$createGroupInstance$70(int i, boolean[] zArr, int i2, String str) {
        if (i == 0) {
            if (this.conference != null) {
                startConferenceGroupCall(false, i2, str, !zArr[0]);
            } else {
                startGroupCall(i2, str, true);
            }
            zArr[0] = false;
            return;
        }
        startScreenCapture(i2, str);
    }

    public void lambda$createGroupInstance$72(int i, int[] iArr, float[] fArr, boolean[] zArr) {
        oe2 oe2Var;
        boolean z;
        int i2;
        u3c u3cVar;
        sp6 sp6Var;
        long j;
        long j2;
        boolean z2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        if (sharedInstance != null && (oe2Var = this.groupCall) != null && i == 0) {
            o1 o1Var = oe2Var.Q;
            sp6 sp6Var2 = oe2Var.P;
            int currentTime = ConnectionsManager.getInstance(oe2Var.C.a).getCurrentTime();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long uptimeMillis = SystemClock.uptimeMillis();
            int i4 = 1;
            int i5 = 0;
            ex7.f(oe2Var.C.a).k(ex7.C2, Long.valueOf(elapsedRealtime));
            boolean z3 = false;
            boolean z4 = false;
            ArrayList arrayList = null;
            while (true) {
                z = z3;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = iArr[i5];
                if (i6 == 0) {
                    i2 = i5;
                    u3cVar = (u3c) oe2Var.d.f(oe2Var.i());
                } else {
                    i2 = i5;
                    u3cVar = (u3c) oe2Var.p.get(i6);
                }
                if (u3cVar != null) {
                    boolean z5 = zArr[i2];
                    u3cVar.hasVoice = z5;
                    z2 = z4;
                    if (z5 || elapsedRealtime - u3cVar.lastVoiceUpdateTime > 500) {
                        u3cVar.hasVoiceDelayed = z5;
                        u3cVar.lastVoiceUpdateTime = elapsedRealtime;
                    }
                    long G1 = dc7.G1(u3cVar.peer);
                    float f = fArr[i2];
                    j = elapsedRealtime;
                    if (f > 0.1f) {
                        if (zArr[i2] && u3cVar.lastTypingDate + 1 < currentTime) {
                            if (j != u3cVar.lastVisibleDate) {
                                u3cVar.active_date = currentTime;
                            }
                            u3cVar.lastTypingDate = currentTime;
                            z = true;
                        }
                        u3cVar.lastSpeakTime = uptimeMillis;
                        u3cVar.amplitude = f;
                        if (sp6Var2.g(G1, null) == null) {
                            int i7 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                            j5 j5Var = oe2Var.C;
                            if (i7 > 0) {
                                k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(G1));
                                StringBuilder o = nu8.o(G1, "add to current speaking ", " ");
                                if (b2 == null) {
                                    str4 = null;
                                } else {
                                    str4 = b2.first_name;
                                }
                                o.append(str4);
                                Log.d("GroupCall", o.toString());
                                j2 = uptimeMillis;
                            } else {
                                j2 = uptimeMillis;
                                bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-G1));
                                StringBuilder o2 = nu8.o(G1, "add to current speaking ", " ");
                                if (O0 == null) {
                                    str3 = null;
                                } else {
                                    str3 = O0.title;
                                }
                                o2.append(str3);
                                Log.d("GroupCall", o2.toString());
                            }
                            sp6Var2.k(G1, u3cVar);
                            z2 = true;
                        } else {
                            j2 = uptimeMillis;
                        }
                        sp6Var = sp6Var2;
                        i3 = currentTime;
                    } else {
                        j2 = uptimeMillis;
                        if (j2 - u3cVar.lastSpeakTime >= 500 && sp6Var2.g(G1, null) != null) {
                            sp6Var2.l(G1);
                            int i8 = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
                            j5 j5Var2 = oe2Var.C;
                            if (i8 > 0) {
                                k2d b22 = mk7.w1(j5Var2.a).b2(Long.valueOf(G1));
                                StringBuilder o3 = nu8.o(G1, "remove from speaking ", " ");
                                if (b22 == null) {
                                    str2 = null;
                                } else {
                                    str2 = b22.first_name;
                                }
                                o3.append(str2);
                                Log.d("GroupCall", o3.toString());
                                sp6Var = sp6Var2;
                                i3 = currentTime;
                            } else {
                                sp6Var = sp6Var2;
                                i3 = currentTime;
                                bxb O02 = mk7.w1(j5Var2.a).O0(Long.valueOf(-G1));
                                StringBuilder o4 = nu8.o(G1, "remove from speaking ", " ");
                                if (O02 == null) {
                                    str = null;
                                } else {
                                    str = O02.title;
                                }
                                o4.append(str);
                                Log.d("GroupCall", o4.toString());
                            }
                            z2 = true;
                        } else {
                            sp6Var = sp6Var2;
                            i3 = currentTime;
                        }
                        u3cVar.amplitude = 0.0f;
                    }
                } else {
                    sp6Var = sp6Var2;
                    j = elapsedRealtime;
                    j2 = uptimeMillis;
                    z2 = z4;
                    i3 = currentTime;
                    if (iArr[i2] != 0) {
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(Long.valueOf(iArr[i2]));
                        arrayList = arrayList2;
                    }
                }
                z3 = z;
                z4 = z2;
                i5 = i2 + 1;
                sp6Var2 = sp6Var;
                currentTime = i3;
                elapsedRealtime = j;
                uptimeMillis = j2;
            }
            sp6 sp6Var3 = sp6Var2;
            boolean z6 = z4;
            ArrayList arrayList3 = arrayList;
            if (arrayList3 != null) {
                oe2Var.m(arrayList3, false, null);
            }
            if (z) {
                oe2Var.B();
                ex7.f(oe2Var.C.a).k(ex7.x2, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
            }
            if (z6) {
                if (sp6Var3.m() > 0) {
                    nm.r(o1Var);
                    nm.i3(o1Var, 550L);
                }
                ex7.f(oe2Var.C.a).k(ex7.z2, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
            }
            float f2 = 0.0f;
            boolean z7 = false;
            int i9 = 0;
            while (i9 < iArr.length) {
                if (iArr[i9] == 0) {
                    if (this.chat != null && this.lastTypingTimeSend < SystemClock.uptimeMillis() - 5000 && fArr[i9] > 0.1f && zArr[i9]) {
                        this.lastTypingTimeSend = SystemClock.uptimeMillis();
                        ?? tLMethod = new TLMethod();
                        tLMethod.action = new TLObject();
                        tLMethod.peer = mk7.o1(this.chat);
                        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new bg1((byte) 14));
                    }
                    ex7 e = ex7.e();
                    Object[] objArr = new Object[i4];
                    objArr[0] = Float.valueOf(fArr[i9]);
                    e.k(ex7.W4, objArr);
                } else {
                    f2 = Math.max(f2, fArr[i9]);
                    z7 = true;
                }
                i9++;
                i4 = 1;
            }
            if (z7) {
                ex7.e().k(ex7.X4, Float.valueOf(f2));
                NativeInstance.AudioLevelsCallback audioLevelsCallback2 = audioLevelsCallback;
                if (audioLevelsCallback2 != null) {
                    audioLevelsCallback2.run(iArr, fArr, zArr);
                }
            }
        }
    }

    public void lambda$createGroupInstance$73(long j, int[] iArr, ArrayList arrayList) {
        if (sharedInstance != null && this.groupCall != null) {
            broadcastUnknownParticipants(j, iArr);
        }
    }

    public void lambda$createGroupInstance$74(int i, long j, int[] iArr) {
        oe2 oe2Var;
        if (sharedInstance != null && (oe2Var = this.groupCall) != null && i == 0) {
            hu0 hu0Var = new hu0(this, j, iArr, (byte) 12);
            ArrayList arrayList = null;
            for (int i2 = 0; i2 < iArr.length; i2++) {
                if (oe2Var.p.get(iArr[i2]) == null && oe2Var.q.get(iArr[i2]) == null && oe2Var.r.get(iArr[i2]) == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Long.valueOf(iArr[i2]));
                }
            }
            if (arrayList == null) {
                ((VoIPService) hu0Var.c).lambda$createGroupInstance$73(hu0Var.b, (int[]) hu0Var.d, null);
            } else {
                oe2Var.m(arrayList, false, hu0Var);
            }
        }
    }

    public void lambda$createGroupInstance$77(boolean z, boolean z2) {
        nm.h3(new g34(this, z, z2, (byte) 3));
    }

    public void lambda$declineIncomingCall$101() {
        if (this.currentState == 10) {
            callEnded();
        }
    }

    public void lambda$declineIncomingCall$102(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof d2d) {
            mk7.w1(this.currentAccount).d4((d2d) tLObject, false);
        }
        if (z21.a) {
            ug4.b("phone.discardCall " + tLObject);
        }
    }

    public void lambda$editCallMember$87(int i, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            mk7.w1(j5.a(i).a).d4((y1d) tLObject, false);
        } else if (tL_error != null && "GROUPCALL_VIDEO_TOO_MUCH".equals(tL_error.text)) {
            this.groupCall.t();
        }
        if (runnable != null) {
            nm.h3(runnable);
        }
    }

    public void lambda$endConnectionServiceCall$124() {
        CallConnection callConnection = this.systemCallConnection;
        if (callConnection != null) {
            int i = this.callDiscardReason;
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    int i3 = 4;
                    if (i != 3) {
                        if (i != 4) {
                            callConnection.setDisconnected(new DisconnectCause(3));
                        } else {
                            callConnection.setDisconnected(new DisconnectCause(7));
                        }
                    } else {
                        if (!this.isOutgoing) {
                            i3 = 5;
                        }
                        callConnection.setDisconnected(new DisconnectCause(i3));
                    }
                } else {
                    callConnection.setDisconnected(new DisconnectCause(1));
                }
            } else {
                if (!this.isOutgoing) {
                    i2 = 6;
                }
                callConnection.setDisconnected(new DisconnectCause(i2));
            }
            this.systemCallConnection.destroy();
            this.systemCallConnection = null;
        }
    }

    public void lambda$getConnectionAndStartCall$103() {
        this.delayedStartOutgoingCall = null;
        startOutgoingCall();
    }

    public void lambda$hangUp$4(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof d2d) {
            mk7.w1(this.currentAccount).d4((d2d) tLObject, false);
        }
    }

    public void lambda$hangUp$5(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof d2d) {
            mk7.w1(this.currentAccount).d4((d2d) tLObject, false);
        }
    }

    public void lambda$initiateActualEncryptedCall$81() {
        Toast.makeText(this, "This call uses TCP which will degrade its quality.", 0).show();
    }

    public void lambda$initiateActualEncryptedCall$82(int[] iArr, float[] fArr, boolean[] zArr) {
        if (sharedInstance != null && this.privateCall != null) {
            ex7.e().k(ex7.W4, Float.valueOf(Math.max(fArr[0], NativeInstance.getOwnAudioLevel())));
            ex7.e().k(ex7.X4, Float.valueOf(fArr[1]));
        }
    }

    public void lambda$initiateActualEncryptedCall$83(int i, int i2) {
        this.remoteAudioState = i;
        this.remoteVideoState = i2;
        checkIsNear();
        for (int i3 = 0; i3 < this.stateListeners.size(); i3++) {
            this.stateListeners.get(i3).onMediaStateUpdated(i, i2);
        }
    }

    public void lambda$initiateActualEncryptedCall$84(int i, int i2) {
        nm.h3(new mu(this, i, i2, (byte) 19));
    }

    public void lambda$loadResources$106() {
        SoundPool soundPool = new SoundPool(1, 0, 0);
        this.soundPool = soundPool;
        this.spConnectingId = soundPool.load(this, 2131624357, 1);
        this.spRingbackID = this.soundPool.load(this, 2131624367, 1);
        this.spFailedID = this.soundPool.load(this, 2131624359, 1);
        this.spEndId = this.soundPool.load(this, 2131624358, 1);
        this.spBusyId = this.soundPool.load(this, 2131624356, 1);
        this.spVoiceChatEndId = this.soundPool.load(this, 2131624354, 1);
        this.spVoiceChatStartId = this.soundPool.load(this, 2131624353, 1);
        this.spVoiceChatConnecting = this.soundPool.load(this, 2131624352, 1);
        this.spAllowTalkId = this.soundPool.load(this, 2131624363, 1);
        this.spStartRecordId = this.soundPool.load(this, 2131624366, 1);
    }

    public void lambda$onBroadcastStateChanged$17(oe2 oe2Var, NativeInstance nativeInstance) {
        if (this.groupCall == oe2Var && this.tgVoip[0] == nativeInstance) {
            this.broadcastListenerRejoining = true;
            createGroupInstance(0, false, true);
        }
    }

    public void lambda$onBroadcastStateChanged$18(oe2 oe2Var, NativeInstance nativeInstance) {
        nm.h3(new def(this, oe2Var, nativeInstance, (byte) 9));
    }

    public void lambda$onCallUpdated$19() {
        this.soundPool.play(this.spBusyId, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    public void lambda$onCallUpdated$20() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        this.spPlayId = this.soundPool.play(this.spRingbackID, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    public void lambda$onCallUpdated$21() {
        this.timeoutRunnable = null;
        declineIncomingCall(3, null);
    }

    public void lambda$onConnectionStateChanged$114() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
            this.spPlayId = 0;
        }
    }

    public void lambda$onConnectionStateChanged$115() {
        int i;
        int i2 = this.spPlayId;
        if (i2 != 0) {
            this.soundPool.stop(i2);
        }
        SoundPool soundPool = this.soundPool;
        if (this.groupCall != null) {
            i = this.spVoiceChatConnecting;
        } else {
            i = this.spConnectingId;
        }
        this.spPlayId = soundPool.play(i, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    public void lambda$onConnectionStateChanged$116(int i) {
        if (this.convertingVoip != null) {
            return;
        }
        if (i == 3 && this.callStartTime == 0) {
            this.callStartTime = SystemClock.elapsedRealtime();
        }
        if (i == 4) {
            callFailed();
            return;
        }
        if (i == 3) {
            Runnable runnable = this.connectingSoundRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.connectingSoundRunnable = null;
            }
            Utilities.e.b(new zmf(this, (byte) 4));
            if (this.groupCall == null && !this.wasEstablished) {
                this.wasEstablished = true;
                if (!this.isProximityNear && !this.privateCall.video) {
                    try {
                        LaunchActivity.R().getFragmentView().performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                nm.i3(new Runnable() {
                    {
                        VoIPService.this = this;
                    }

                    @Override
                    public void run() {
                        if (VoIPService.this.tgVoip[0] != null) {
                            ubb c = ubb.c(VoIPService.this.currentAccount);
                            int statsNetworkType = VoIPService.this.getStatsNetworkType();
                            int[] iArr = c.n;
                            iArr[statsNetworkType] = iArr[statsNetworkType] + 5;
                            c.m();
                            nm.i3(this, 5000L);
                        }
                    }
                }, 5000L);
                boolean z = this.isOutgoing;
                int i2 = this.currentAccount;
                if (z) {
                    ubb.c(i2).i(getStatsNetworkType(), 0, 1);
                } else {
                    ubb.c(i2).g(getStatsNetworkType(), 0, 1);
                }
            }
        }
        if (i == 5 && !this.isCallEnded) {
            Utilities.e.b(new zmf(this, (byte) 5));
        }
        dispatchStateChanged(i);
    }

    public void lambda$onCreate$105(AudioDeviceInfo audioDeviceInfo) {
        int i = 0;
        this.bluetoothScoConnecting = false;
        boolean isBluetoothDevice = VoipAudioManager.isBluetoothDevice(audioDeviceInfo);
        this.bluetoothScoActive = isBluetoothDevice;
        if (isBluetoothDevice) {
            this.needSwitchToBluetoothAfterScoActivates = false;
            this.currentBluetoothDeviceName = audioDeviceInfo.getProductName().toString();
        }
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public static void lambda$onDestroy$94() {
        ex7.e().k(ex7.E2, new Object[0]);
    }

    public static void lambda$onDestroy$95(AudioManager audioManager) {
        synchronized (sync) {
            if (setModeRunnable == null) {
                return;
            }
            setModeRunnable = null;
            try {
                audioManager.setMode(0);
            } catch (SecurityException e) {
                if (z21.a) {
                    ug4.e("Error setting audio more to normal", e);
                }
            }
        }
    }

    public void lambda$onDestroy$96() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
        }
    }

    public void lambda$onGroupCallUpdated$16() {
        lambda$createGroupInstance$75(0, 1, false);
    }

    public void lambda$onSignalBarCountChanged$119(int i) {
        this.signalBarCount = i;
        for (int i2 = 0; i2 < this.stateListeners.size(); i2++) {
            this.stateListeners.get(i2).onSignalBarsCountChanged(i);
        }
    }

    public void lambda$onStartCommand$1(Boolean bool) {
        if (sharedInstance == null || !bool.booleanValue()) {
            return;
        }
        setMicMute(false, false, true);
    }

    public void lambda$onStartCommand$2() {
        this.delayedStartOutgoingCall = null;
        startOutgoingCall();
    }

    public void lambda$onStartCommand$3() {
        ex7.f(this.currentAccount).k(ex7.V4, new Object[0]);
    }

    public void lambda$playAllowTalkSound$118() {
        this.soundPool.play(this.spAllowTalkId, 0.5f, 0.5f, 0, 0, 1.0f);
    }

    public void lambda$playConnectedSound$85() {
        this.soundPool.play(this.spVoiceChatStartId, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public void lambda$playStartRecordSound$117() {
        this.soundPool.play(this.spStartRecordId, 0.5f, 0.5f, 0, 0, 1.0f);
    }

    public void lambda$processAcceptedCall$22(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error != null) {
            callFailed();
            return;
        }
        this.privateCall = ((ojd) tLObject).phone_call;
        initiateActualEncryptedCall();
    }

    public void lambda$processAcceptedCall$23(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new kmf(this, tL_error, tLObject, (byte) 1));
    }

    public void lambda$setMicMute$0() {
        if (this.updateNotificationRunnable == null) {
            return;
        }
        this.updateNotificationRunnable = null;
        showNotification(getTitle(), getRoundAvatarBitmap(this, this.currentAccount, this.chat));
    }

    public void lambda$setupCaptureDevice$14() {
        this.micSwitching = false;
    }

    public void lambda$startConferenceGroupCall$34(TLObject tLObject, j5 j5Var, TLRPC.TL_error tL_error) {
        boolean z = tLObject instanceof y1d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (z) {
            y1d y1dVar = (y1d) tLObject;
            mk7.w1(this.currentAccount).o4(y1dVar.users, false);
            mk7.w1(this.currentAccount).h4(y1dVar.chats, false);
            ArrayList A0 = mk7.A0(y1dVar, ayc.class);
            int size = A0.size();
            r3c r3cVar = null;
            int i = 0;
            while (i < size) {
                Object obj = A0.get(i);
                i++;
                r3cVar = ((ayc) obj).call;
            }
            if (r3cVar != null) {
                try {
                    this.groupCallBottomSheetLatch.await(800L, timeUnit);
                } catch (InterruptedException e) {
                    ug4.g(e, true);
                }
                this.groupCall.w(j5Var, r3cVar);
                this.groupCall.l(true);
                mk7.w1(this.currentAccount).m4(0L, this.groupCall);
                this.conference.inputGroupCall = new TLObject();
                ConferenceCall conferenceCall = this.conference;
                y6c y6cVar = conferenceCall.inputGroupCall;
                y6cVar.id = r3cVar.id;
                y6cVar.access_hash = r3cVar.access_hash;
                hre.a(conferenceCall.groupCall, r3cVar);
                conferenceCall.groupCall = r3cVar;
                startConferenceGroupCall(false, 0, null, false);
                HashSet<Long> hashSet = this.inviteUsersToConference;
                if (hashSet != null) {
                    Iterator<Long> it = hashSet.iterator();
                    while (it.hasNext()) {
                        long longValue = it.next().longValue();
                        oe2 oe2Var = this.groupCall;
                        if (oe2Var != null) {
                            oe2Var.a(longValue);
                        }
                    }
                }
                jlf jlfVar = jlf.p1;
                if (jlfVar != null) {
                    jlfVar.d();
                }
                og5.O0(LaunchActivity.N1, j5.a(this.currentAccount), null, null, false, null);
            }
        } else if (tLObject instanceof ijd) {
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e2) {
                ug4.g(e2, true);
            }
            ijd ijdVar = (ijd) tLObject;
            this.groupCall.v(j5Var, 0L, ijdVar);
            this.groupCall.l(true);
            mk7.w1(this.currentAccount).m4(0L, this.groupCall);
            this.conference.inputGroupCall = new TLObject();
            ConferenceCall conferenceCall2 = this.conference;
            y6c y6cVar2 = conferenceCall2.inputGroupCall;
            r3c r3cVar2 = ijdVar.call;
            y6cVar2.id = r3cVar2.id;
            y6cVar2.access_hash = r3cVar2.access_hash;
            conferenceCall2.groupCall = r3cVar2;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet2 = this.inviteUsersToConference;
            if (hashSet2 != null) {
                Iterator<Long> it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    long longValue2 = it2.next().longValue();
                    oe2 oe2Var2 = this.groupCall;
                    if (oe2Var2 != null) {
                        oe2Var2.a(longValue2);
                    }
                }
            }
            jlf jlfVar2 = jlf.p1;
            if (jlfVar2 != null) {
                jlfVar2.d();
            }
            og5.O0(LaunchActivity.N1, j5.a(this.currentAccount), null, null, false, null);
        } else {
            ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
            hangUp(0);
        }
    }

    public void lambda$startConferenceGroupCall$35(j5 j5Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf(this, tLObject, j5Var, tL_error, (byte) 0));
    }

    public void lambda$startConferenceGroupCall$36(TLObject tLObject, int i, String str, TLRPC.TL_error tL_error) {
        if (tLObject instanceof ijd) {
            ijd ijdVar = (ijd) tLObject;
            mk7.w1(this.currentAccount).o4(ijdVar.users, false);
            mk7.w1(this.currentAccount).h4(ijdVar.chats, false);
            this.groupCall.v(j5.a(this.currentAccount), 0L, ijdVar);
            ConferenceCall conferenceCall = this.conference;
            conferenceCall.groupCall = ijdVar.call;
            conferenceCall.inputGroupCall = this.joinConference;
            startConferenceGroupCall(false, i, str, false);
        } else if (tL_error != null) {
            ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
            hangUp(0);
        }
    }

    public void lambda$startConferenceGroupCall$37(int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new wcb((byte) 4, i, this, tLObject, tL_error, str));
    }

    public static void lambda$startConferenceGroupCall$38() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    public void lambda$startConferenceGroupCall$39(int i) {
        this.mySource[0] = i;
    }

    public void lambda$startConferenceGroupCall$40(u3c u3cVar) {
        this.mySource[0] = u3cVar.source;
    }

    public void lambda$startConferenceGroupCall$41(y1d y1dVar, long j) {
        int i;
        rvc rvcVar = y1dVar.update;
        if (rvcVar instanceof zyc) {
            TLRPC.Message message = ((zyc) rvcVar).message;
            if (message != null && (message.action instanceof yec)) {
                i = message.id;
            }
            i = 0;
        } else if (rvcVar instanceof nyc) {
            i = ((nyc) rvcVar).id;
        } else {
            if (y1dVar.updates != null) {
                for (int i2 = 0; i2 < y1dVar.updates.size(); i2++) {
                    rvc rvcVar2 = y1dVar.updates.get(i2);
                    if (rvcVar2 instanceof zyc) {
                        TLRPC.Message message2 = ((zyc) rvcVar2).message;
                        if (message2 != null && (message2.action instanceof yec)) {
                            i = message2.id;
                            break;
                        }
                    } else if (rvcVar2 instanceof nyc) {
                        i = ((nyc) rvcVar2).id;
                        break;
                    }
                }
            }
            i = 0;
        }
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null && i != 0) {
            HashMap hashMap = oe2Var.k;
            Long valueOf = Long.valueOf(j);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
    }

    public void lambda$startConferenceGroupCall$42(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kb6 kb6Var = new kb6(34, this.currentAccount, new x73(), T.getContext(), T);
        kb6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        kb6Var.show();
    }

    public static void lambda$startConferenceGroupCall$43(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof noc) {
                    arrayList2.add(Long.valueOf(((k2d) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    public static void lambda$startConferenceGroupCall$44(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new lmf(tLObject, arrayList, arrayList2, runnable, (byte) 1));
    }

    public void lambda$startConferenceGroupCall$45(HashSet hashSet, String str) {
        lee leeVar = new lee();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                oe2Var.u(longValue);
            }
            arrayList.add(mk7.w1(this.currentAccount).b2(l));
            ArrayList<sbc> arrayList4 = leeVar.id;
            mk7 w1 = mk7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        nmf nmfVar = new nmf(this, arrayList, arrayList2, arrayList3, str, (byte) 1);
        if (t9f.h(this.currentAccount).p()) {
            nmfVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(leeVar, new xve(arrayList, arrayList2, nmfVar, (byte) 4));
        }
    }

    public void lambda$startConferenceGroupCall$46(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        VoIPService voIPService;
        if (tLObject instanceof y1d) {
            y1d y1dVar = (y1d) tLObject;
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            voIPService = this;
            nm.h3(new qmf(voIPService, y1dVar, j, (byte) 1));
        } else {
            voIPService = this;
            if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                hashSet.add(Long.valueOf(j));
            }
        }
        if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
            nm.h3(new rmf(voIPService, hashSet, str, (byte) 1));
        }
    }

    public void lambda$startConferenceGroupCall$47(TLObject tLObject, olc olcVar, uae uaeVar) {
        if (tLObject instanceof hjd) {
            hjd hjdVar = (hjd) tLObject;
            Uri parse = Uri.parse(hjdVar.link);
            char c = 1;
            ?? tLMethod = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLMethod.peer = tLObject2;
            tLObject2.access_hash = olcVar.access_hash;
            tLObject2.id = olcVar.id;
            ?? tLObject3 = new TLObject();
            tLMethod.reason = tLObject3;
            tLObject3.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
            tLMethod.duration = (int) (getCallDuration() / 1000);
            tLMethod.connection_id = 0L;
            tLMethod.video = this.inviteUsersToConferenceVideo;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
            String str = hjdVar.link;
            int size = this.inviteUsersToConference.size();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            HashSet hashSet = new HashSet();
            Iterator<Long> it = this.inviteUsersToConference.iterator();
            while (it.hasNext()) {
                Long next = it.next();
                long longValue = next.longValue();
                ?? tLMethod2 = new TLMethod();
                mk7 w1 = mk7.w1(this.currentAccount);
                tLMethod2.user_id = w1.u1(w1.b2(next));
                tLMethod2.call = uaeVar.call;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new fmf(this, longValue, hashSet, atomicInteger, size, str, (byte) 0));
                c = c;
            }
            this.privateCall = null;
            ex7 f = ex7.f(this.currentAccount);
            Long valueOf = Long.valueOf(this.groupCall.b.id);
            Object[] objArr = new Object[3];
            objArr[0] = 0L;
            objArr[c] = valueOf;
            objArr[2] = Boolean.FALSE;
            f.k(ex7.x2, objArr);
        }
    }

    public void lambda$startConferenceGroupCall$48(olc olcVar, uae uaeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf(this, tLObject, olcVar, uaeVar, (byte) 3));
    }

    public void lambda$startConferenceGroupCall$49(y1d y1dVar, long j) {
        int i;
        rvc rvcVar = y1dVar.update;
        if (rvcVar instanceof zyc) {
            TLRPC.Message message = ((zyc) rvcVar).message;
            if (message != null && (message.action instanceof yec)) {
                i = message.id;
            }
            i = 0;
        } else if (rvcVar instanceof nyc) {
            i = ((nyc) rvcVar).id;
        } else {
            if (y1dVar.updates != null) {
                for (int i2 = 0; i2 < y1dVar.updates.size(); i2++) {
                    rvc rvcVar2 = y1dVar.updates.get(i2);
                    if (rvcVar2 instanceof zyc) {
                        TLRPC.Message message2 = ((zyc) rvcVar2).message;
                        if (message2 != null && (message2.action instanceof yec)) {
                            i = message2.id;
                            break;
                        }
                    } else if (rvcVar2 instanceof nyc) {
                        i = ((nyc) rvcVar2).id;
                        break;
                    }
                }
            }
            i = 0;
        }
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null && i != 0) {
            HashMap hashMap = oe2Var.k;
            Long valueOf = Long.valueOf(j);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
    }

    public void lambda$startConferenceGroupCall$50(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kb6 kb6Var = new kb6(34, this.currentAccount, new x73(), T.getContext(), T);
        kb6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        kb6Var.show();
    }

    public static void lambda$startConferenceGroupCall$51(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof noc) {
                    arrayList2.add(Long.valueOf(((k2d) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    public static void lambda$startConferenceGroupCall$52(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new lmf(tLObject, arrayList, arrayList2, runnable, (byte) 0));
    }

    public void lambda$startConferenceGroupCall$53(HashSet hashSet, String str) {
        lee leeVar = new lee();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                oe2Var.u(longValue);
            }
            arrayList.add(mk7.w1(this.currentAccount).b2(l));
            ArrayList<sbc> arrayList4 = leeVar.id;
            mk7 w1 = mk7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        nmf nmfVar = new nmf(this, arrayList, arrayList2, arrayList3, str, (byte) 0);
        if (t9f.h(this.currentAccount).p()) {
            nmfVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(leeVar, new xve(arrayList, arrayList2, nmfVar, (byte) 3));
        }
    }

    public void lambda$startConferenceGroupCall$54(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof y1d) {
            y1d y1dVar = (y1d) tLObject;
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            nm.h3(new qmf(this, y1dVar, j, (byte) 0));
        } else if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
            hashSet.add(Long.valueOf(j));
        }
        if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
            nm.h3(new rmf(this, hashSet, str, (byte) 0));
        }
    }

    public void lambda$startConferenceGroupCall$55(ArrayList arrayList, boolean z) {
        char c;
        olc olcVar;
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            conferenceCall.joined();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                c = 1;
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                this.conference.applyUpdate(0, (byc) obj, true, null);
            }
            this.conference.forcePoll();
            this.groupCall.l(z);
            startGroupCheckShortpoll();
            long j = 0;
            if (this.captureDevice[1] != 0) {
                createGroupInstance(1, false, true);
            }
            for (int i2 = 0; i2 < 2; i2++) {
                NativeInstance nativeInstance = this.tgVoip[i2];
                if (nativeInstance != null) {
                    nativeInstance.setConferenceCallId(this.conference.getCallId());
                }
            }
            nm.i3(this.destroyConvertingRunnable, 5000L);
            if (this.inviteUsersToConference != null && (olcVar = this.privateCall) != null && this.groupCall != null) {
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLMethod.call = tLObject;
                r3c r3cVar = this.groupCall.b;
                tLObject.id = r3cVar.id;
                tLObject.access_hash = r3cVar.access_hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new xve(this, olcVar, tLMethod, (byte) 2));
            }
            long[] jArr = this.inviteUsers;
            if (jArr != null) {
                String str = this.groupCall.b.invite_link;
                int length = jArr.length;
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet = new HashSet();
                long[] jArr2 = this.inviteUsers;
                int length2 = jArr2.length;
                int i3 = 0;
                while (true) {
                    char c2 = c;
                    long j2 = j;
                    if (i3 < length2) {
                        long j3 = jArr2[i3];
                        this.groupCall.a(j3);
                        ?? tLMethod2 = new TLMethod();
                        oe2 oe2Var = this.groupCall;
                        tLMethod2.call = oe2Var.h(oe2Var.a);
                        tLMethod2.user_id = mk7.w1(this.currentAccount).s1(j3);
                        tLMethod2.video = this.videoCall;
                        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new fmf(this, j3, hashSet, atomicInteger, length, str, (byte) 1));
                        i3++;
                        j = j2;
                        c = c2;
                        length2 = length2;
                    } else {
                        this.inviteUsers = null;
                        ex7 f = ex7.f(this.currentAccount);
                        Long valueOf = Long.valueOf(j2);
                        Long valueOf2 = Long.valueOf(this.groupCall.b.id);
                        Object[] objArr = new Object[3];
                        objArr[0] = valueOf;
                        objArr[c2] = valueOf2;
                        objArr[2] = Boolean.FALSE;
                        f.k(ex7.x2, objArr);
                        return;
                    }
                }
            }
        }
    }

    public void lambda$startConferenceGroupCall$56(TLRPC.TL_error tL_error, String str) {
        if ("JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            hangUp(2);
        } else if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
            startConferenceGroupCall(false, 0, str, false);
        } else if (tL_error.text.startsWith("CONF_WRITE_CHAIN_INVALID")) {
            stopSelf();
        } else if ("GROUPCALL_INVALID".equals(tL_error.text)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                v41.b0(T).Q(2131624098, 36, fj6.M0(2131751745, null)).j().s = false;
            }
            hangUp(0);
        } else {
            ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
            hangUp(0);
        }
    }

    public void lambda$startConferenceGroupCall$57(int i, boolean z, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            nm.h3(new gmf(this, i, (byte) 3));
            y1d y1dVar = (y1d) tLObject;
            long selfId = getSelfId();
            ArrayList A0 = mk7.A0(y1dVar, byc.class);
            ArrayList z0 = mk7.z0(y1dVar, ayc.class);
            int size = z0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = z0.get(i2);
                i2++;
                r3c r3cVar = ((ayc) obj).call;
                oe2 oe2Var = this.groupCall;
                if (oe2Var != null) {
                    oe2Var.w(j5.a(this.currentAccount), r3cVar);
                }
                ConferenceCall conferenceCall = this.conference;
                if (conferenceCall != null) {
                    hre.a(conferenceCall.groupCall, r3cVar);
                    conferenceCall.groupCall = r3cVar;
                }
            }
            ArrayList z02 = mk7.z0(y1dVar, fyc.class);
            int size2 = z02.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = z02.get(i3);
                i3++;
                fyc fycVar = (fyc) obj2;
                int size3 = fycVar.participants.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size3) {
                        u3c u3cVar = fycVar.participants.get(i4);
                        if (dc7.G1(u3cVar.peer) == selfId) {
                            nm.h3(new hmf(this, u3cVar, (byte) 1));
                            if (z21.a) {
                                h50.q(u3cVar.source, new StringBuilder("join source = "));
                            }
                        } else {
                            i4++;
                        }
                    }
                }
            }
            ArrayList z03 = mk7.z0(y1dVar, cyc.class);
            int size4 = z03.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = z03.get(i5);
                i5++;
                cyc cycVar = (cyc) obj3;
                if (!cycVar.presentation) {
                    this.myParams = cycVar.params;
                }
            }
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            nm.h3(new u5f(this, A0, z, (byte) 5));
            return;
        }
        nm.h3(new def(this, tL_error, str, (byte) 8));
    }

    public void lambda$startConferenceGroupCall$58(String str, int i, boolean z) {
        ?? tLMethod = new TLMethod();
        tLMethod.muted = this.micMute;
        boolean z2 = false;
        if (this.videoState[0] != 2) {
            z2 = true;
        }
        tLMethod.video_stopped = z2;
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            tLMethod.call = conferenceCall.inputGroupCall;
            tLMethod.flags |= 8;
            tLMethod.public_key = conferenceCall.getMyPublicKey();
            tLMethod.block = this.conference.getLastBlock();
        } else {
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                tLMethod.call = oe2Var.h(oe2Var.a);
            }
        }
        ?? tLObject = new TLObject();
        tLMethod.params = tLObject;
        tLObject.data = str;
        if (!TextUtils.isEmpty(this.joinHash)) {
            tLMethod.invite_hash = this.joinHash;
            tLMethod.flags |= 2;
        }
        g8c g8cVar = this.groupCallPeer;
        if (g8cVar != null) {
            tLMethod.join_as = g8cVar;
        } else {
            ?? tLObject2 = new TLObject();
            tLMethod.join_as = tLObject2;
            tLObject2.user_id = t9f.h(j5.a(this.currentAccount).a).e();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mn3(i, str, this, z));
    }

    public void lambda$startConferenceGroupCall$59(Runnable runnable) {
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            conferenceCall.generateAddSelfBlock();
            runnable.run();
            for (int i = 0; i < 2; i++) {
                NativeInstance nativeInstance = this.tgVoip[i];
                if (nativeInstance != null) {
                    nativeInstance.setConferenceCallId(this.conference.getCallId());
                }
            }
        }
    }

    public void lambda$startConnectingSound$86() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        int play = this.soundPool.play(this.spConnectingId, 1.0f, 1.0f, 0, -1, 1.0f);
        this.spPlayId = play;
        if (play == 0) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10();
            this.connectingSoundRunnable = anonymousClass10;
            nm.i3(anonymousClass10, 100L);
        }
    }

    public void lambda$startGroupCall$24(ayc aycVar) {
        if (sharedInstance == null) {
            return;
        }
        r3c r3cVar = this.groupCall.b;
        r3c r3cVar2 = aycVar.call;
        r3cVar.access_hash = r3cVar2.access_hash;
        r3cVar.id = r3cVar2.id;
        mk7 w1 = mk7.w1(this.currentAccount);
        oe2 oe2Var = this.groupCall;
        w1.m4(oe2Var.c, oe2Var);
        startGroupCall(0, null, false);
    }

    public void lambda$startGroupCall$25(TLRPC.TL_error tL_error) {
        ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
        hangUp(0);
    }

    public void lambda$startGroupCall$26(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            try {
                this.groupCallBottomSheetLatch.await(800L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                ug4.g(e, true);
            }
            y1d y1dVar = (y1d) tLObject;
            int i = 0;
            while (true) {
                if (i >= y1dVar.updates.size()) {
                    break;
                }
                rvc rvcVar = y1dVar.updates.get(i);
                if (rvcVar instanceof ayc) {
                    nm.h3(new lkf(this, (ayc) rvcVar, (byte) 4));
                    break;
                }
                i++;
            }
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            return;
        }
        nm.h3(new imf(this, tL_error, (byte) 2));
    }

    public static void lambda$startGroupCall$27() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    public void lambda$startGroupCall$28(int i) {
        this.mySource[0] = i;
    }

    public void lambda$startGroupCall$29(u3c u3cVar) {
        this.mySource[0] = u3cVar.source;
    }

    public void lambda$startGroupCall$30(boolean z) {
        this.groupCall.l(z);
    }

    public void lambda$startGroupCall$31(TLRPC.TL_error tL_error) {
        dxb P0;
        if ("JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            if (this.chat != null && (P0 = mk7.w1(this.currentAccount).P0(this.chat.id)) != null) {
                boolean z = P0 instanceof yxb;
                int i = P0.flags;
                if (z) {
                    P0.flags = i & (-32769);
                } else {
                    P0.flags = i & (-67108865);
                }
                P0.groupcall_default_join_as = null;
                z26.B1 = null;
            }
            hangUp(2);
        } else if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
            createGroupInstance(0, false, false);
        } else {
            if ("GROUPCALL_INVALID".equals(tL_error.text) && this.chat != null) {
                mk7.w1(this.currentAccount).h3(0, this.chat.id, true);
            }
            ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
            hangUp(0);
        }
    }

    public void lambda$startGroupCall$32(int i, boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            nm.h3(new gmf(this, i, (byte) 0));
            y1d y1dVar = (y1d) tLObject;
            long selfId = getSelfId();
            int size = y1dVar.updates.size();
            for (int i2 = 0; i2 < size; i2++) {
                rvc rvcVar = y1dVar.updates.get(i2);
                if (rvcVar instanceof fyc) {
                    fyc fycVar = (fyc) rvcVar;
                    int size2 = fycVar.participants.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            u3c u3cVar = fycVar.participants.get(i3);
                            if (dc7.G1(u3cVar.peer) == selfId) {
                                nm.h3(new hmf(this, u3cVar, (byte) 0));
                                if (z21.a) {
                                    h50.q(u3cVar.source, new StringBuilder("join source = "));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                } else if (rvcVar instanceof cyc) {
                    cyc cycVar = (cyc) rvcVar;
                    if (!cycVar.presentation) {
                        this.myParams = cycVar.params;
                    }
                }
            }
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            nm.h3(new f18(this, z, (byte) 25));
            startGroupCheckShortpoll();
            return;
        }
        nm.h3(new imf(this, tL_error, (byte) 0));
    }

    public void lambda$startGroupCheckShortpoll$64(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (this.shortPollRunnable != null && sharedInstance != null && this.groupCall != null) {
            if (tLObject instanceof ijd) {
                ijd ijdVar = (ijd) tLObject;
                mk7.w1(this.currentAccount).o4(ijdVar.users, false);
                mk7.w1(this.currentAccount).h4(ijdVar.chats, false);
                this.groupCall.w(j5.a(this.currentAccount), ijdVar.call);
                this.groupCall.l(true);
                this.shortPollRunnable = null;
                this.checkRequestId = 0;
                startGroupCheckShortpoll();
            } else if (tL_error != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                stopSelf();
            }
        }
    }

    public void lambda$startGroupCheckShortpoll$65(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new kmf(this, tLObject, tL_error));
    }

    public void lambda$startGroupCheckShortpoll$66(TLRPC.TL_error tL_error, TLObject tLObject, iae iaeVar) {
        boolean z;
        boolean z2;
        r3c r3cVar;
        if (this.shortPollRunnable != null && sharedInstance != null && this.groupCall != null) {
            if (this.conference != null && tL_error != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text) && this.groupCall.h(true) != null && this.groupCall.h(false) != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.groupCall.h(false);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 1));
                return;
            }
            this.shortPollRunnable = null;
            this.checkRequestId = 0;
            if (tLObject instanceof Vector) {
                ArrayList<Integer> intArray = ((Vector) tLObject).toIntArray();
                int i = this.mySource[0];
                if (i != 0 && iaeVar.sources.contains(Integer.valueOf(i)) && !intArray.contains(Integer.valueOf(this.mySource[0]))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = this.mySource[1];
                if (i2 != 0 && iaeVar.sources.contains(Integer.valueOf(i2)) && !intArray.contains(Integer.valueOf(this.mySource[1]))) {
                    z = true;
                }
                z = false;
            } else {
                if (tL_error != null && tL_error.code == 400) {
                    int i3 = this.mySource[1];
                    if (i3 != 0 && iaeVar.sources.contains(Integer.valueOf(i3))) {
                        z = true;
                    } else {
                        z2 = true;
                        z = false;
                    }
                } else {
                    z = false;
                }
                z2 = z;
            }
            if (z2) {
                createGroupInstance(0, false, false);
            }
            if (z) {
                createGroupInstance(1, false, false);
            }
            int[] iArr = this.mySource;
            if (iArr[1] != 0 || iArr[0] != 0 || ((r3cVar = this.groupCall.b) != null && r3cVar.rtmp_stream)) {
                startGroupCheckShortpoll();
            }
        }
    }

    public void lambda$startGroupCheckShortpoll$67(iae iaeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf(this, tL_error, tLObject, (Object) iaeVar, (byte) 2));
    }

    public void lambda$startGroupCheckShortpoll$68() {
        oe2 oe2Var;
        r3c r3cVar;
        if (this.shortPollRunnable != null && sharedInstance != null && (oe2Var = this.groupCall) != null) {
            int[] iArr = this.mySource;
            if (iArr[0] != 0 || iArr[1] != 0 || ((r3cVar = oe2Var.b) != null && r3cVar.rtmp_stream)) {
                iae iaeVar = new iae();
                y6c h = this.groupCall.h(true);
                oe2 oe2Var2 = this.groupCall;
                if (h != null) {
                    iaeVar.call = oe2Var2.h(true);
                } else {
                    iaeVar.call = oe2Var2.h(false);
                }
                int i = 0;
                while (true) {
                    int[] iArr2 = this.mySource;
                    if (i < iArr2.length) {
                        int i2 = iArr2[i];
                        if (i2 != 0) {
                            iaeVar.sources.add(Integer.valueOf(i2));
                        }
                        i++;
                    } else {
                        this.checkRequestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(iaeVar, new jmf(this, iaeVar, (byte) 0));
                        return;
                    }
                }
            }
        }
    }

    public void lambda$startOutgoingCall$10(byte[] bArr, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf(this, tL_error, tLObject, (Object) bArr, (byte) 1));
    }

    public void lambda$startOutgoingCall$11(cn7 cn7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        cn7 cn7Var2;
        this.callReqId = 0;
        if (this.endCallAfterRequest) {
            callEnded();
        } else if (tL_error == null) {
            udd uddVar = (udd) tLObject;
            if (tLObject instanceof vdd) {
                byte[] bArr = uddVar.p;
                int i = uddVar.g;
                Pattern pattern = Utilities.a;
                if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                    callFailed();
                    return;
                }
                byte[] bArr2 = uddVar.p;
                cn7Var.K();
                cn7Var.y = bArr2;
                int i2 = uddVar.g;
                cn7Var.K();
                cn7Var.H = i2;
                int i3 = uddVar.version;
                cn7Var.K();
                cn7Var.x = i3;
                cn7Var.K();
                int i4 = cn7Var.x;
                cn7Var.K();
                int i5 = cn7Var.H;
                cn7Var.K();
                cn7Var2 = cn7Var;
                cn7Var.a.b(new kr1(cn7Var2, i4, i5, cn7Var.y, (byte) 10));
            } else {
                cn7Var2 = cn7Var;
            }
            byte[] bArr3 = new byte[256];
            for (int i6 = 0; i6 < 256; i6++) {
                bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ uddVar.random[i6]);
            }
            cn7Var2.K();
            BigInteger valueOf = BigInteger.valueOf(cn7Var2.H);
            BigInteger bigInteger = new BigInteger(1, bArr3);
            cn7Var2.K();
            byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, cn7Var2.y)).toByteArray();
            if (byteArray.length > 256) {
                byte[] bArr4 = new byte[256];
                System.arraycopy(byteArray, 1, bArr4, 0, 256);
                byteArray = bArr4;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.user_id = mk7.w1(this.currentAccount).u1(this.user);
            ulc ulcVar = new ulc();
            tLMethod.protocol = ulcVar;
            tLMethod.video = this.videoCall;
            ulcVar.udp_p2p = true;
            ulcVar.udp_reflector = true;
            ulcVar.min_layer = 65;
            ulcVar.max_layer = Instance.getConnectionMaxLayer();
            Collections.addAll(tLMethod.protocol.library_versions, NativeInstance.getAllVersions());
            this.g_a = byteArray;
            tLMethod.g_a_hash = Utilities.o(byteArray.length, byteArray, 0);
            tLMethod.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new jmf(this, bArr3, (byte) 1), 65536);
        } else {
            if (z21.a) {
                ug4.d("Error on getDhConfig " + tL_error);
            }
            callFailed();
        }
    }

    public static void lambda$startOutgoingCall$6() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    public void lambda$startOutgoingCall$7(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (z21.a) {
            if (tL_error != null) {
                ug4.d("error on phone.discardCall: " + tL_error);
            } else {
                ug4.b("phone.discardCall " + tLObject);
            }
        }
        nm.h3(new emf(this, (byte) 26));
    }

    public void lambda$startOutgoingCall$8() {
        this.timeoutRunnable = null;
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.peer = tLObject;
        olc olcVar = this.privateCall;
        tLObject.access_hash = olcVar.access_hash;
        tLObject.id = olcVar.id;
        tLMethod.reason = new TLObject();
        ug4.d("discardCall " + tLMethod.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 0), 65536);
    }

    public void lambda$startOutgoingCall$9(TLRPC.TL_error tL_error, TLObject tLObject, byte[] bArr) {
        if (tL_error == null) {
            this.privateCall = ((ojd) tLObject).phone_call;
            this.a_or_b = bArr;
            dispatchStateChanged(13);
            if (this.endCallAfterRequest) {
                hangUp();
                return;
            }
            if (this.pendingUpdates.size() > 0 && this.privateCall != null) {
                ArrayList<olc> arrayList = this.pendingUpdates;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    olc olcVar = arrayList.get(i);
                    i++;
                    onCallUpdated(olcVar);
                }
                this.pendingUpdates.clear();
            }
            emf emfVar = new emf(this, (byte) 21);
            this.timeoutRunnable = emfVar;
            nm.i3(emfVar, mk7.w1(this.currentAccount).e3);
        } else if (tL_error.code == 400 && "PARTICIPANT_VERSION_OUTDATED".equals(tL_error.text)) {
            callFailed("ERROR_PEER_OUTDATED");
        } else {
            int i2 = tL_error.code;
            if (i2 == 403) {
                callFailed("ERROR_PRIVACY");
            } else if (i2 == 406) {
                callFailed("ERROR_LOCALIZED");
            } else {
                if (z21.a) {
                    ug4.d("Error on phone.requestCall: " + tL_error);
                }
                callFailed();
            }
        }
    }

    public void lambda$startRingtoneAndVibration$93(MediaPlayer mediaPlayer) {
        try {
            this.ringtonePlayer.start();
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    public void lambda$startScreenCapture$60(int i) {
        this.mySource[1] = i;
    }

    public void lambda$startScreenCapture$61(y1d y1dVar) {
        if (this.tgVoip[1] != null) {
            long selfId = getSelfId();
            int size = y1dVar.updates.size();
            for (int i = 0; i < size; i++) {
                rvc rvcVar = y1dVar.updates.get(i);
                if (rvcVar instanceof cyc) {
                    cyc cycVar = (cyc) rvcVar;
                    if (cycVar.presentation) {
                        this.tgVoip[1].setJoinResponsePayload(cycVar.params.data);
                    }
                } else if (rvcVar instanceof fyc) {
                    fyc fycVar = (fyc) rvcVar;
                    int size2 = fycVar.participants.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            u3c u3cVar = fycVar.participants.get(i2);
                            if (dc7.G1(u3cVar.peer) == selfId) {
                                v3c v3cVar = u3cVar.presentation;
                                if (v3cVar != null) {
                                    if ((v3cVar.flags & 2) != 0) {
                                        this.mySource[1] = v3cVar.audio_source;
                                    } else {
                                        int size3 = v3cVar.source_groups.size();
                                        for (int i3 = 0; i3 < size3; i3++) {
                                            w3c w3cVar = u3cVar.presentation.source_groups.get(i3);
                                            if (w3cVar.sources.size() > 0) {
                                                this.mySource[1] = w3cVar.sources.get(0).intValue();
                                            }
                                        }
                                    }
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    public void lambda$startScreenCapture$62(TLRPC.TL_error tL_error) {
        dxb P0;
        if ("GROUPCALL_VIDEO_TOO_MUCH".equals(tL_error.text)) {
            this.groupCall.t();
        } else if ("JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            if (this.chat != null && (P0 = mk7.w1(this.currentAccount).P0(this.chat.id)) != null) {
                boolean z = P0 instanceof yxb;
                int i = P0.flags;
                if (z) {
                    P0.flags = i & (-32769);
                } else {
                    P0.flags = i & (-67108865);
                }
                P0.groupcall_default_join_as = null;
                z26.B1 = null;
            }
            hangUp(2);
        } else if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
            createGroupInstance(1, false, false);
        } else if ("GROUPCALL_INVALID".equals(tL_error.text) && this.chat != null) {
            mk7.w1(this.currentAccount).h3(0, this.chat.id, true);
        }
    }

    public void lambda$startScreenCapture$63(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            nm.h3(new gmf(this, i, (byte) 4));
            y1d y1dVar = (y1d) tLObject;
            nm.h3(new lkf(this, y1dVar, (byte) 3));
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            startGroupCheckShortpoll();
            return;
        }
        nm.h3(new imf(this, tL_error, (byte) 1));
    }

    public void lambda$stopScreenCapture$15(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            mk7.w1(this.currentAccount).d4((y1d) tLObject, false);
        }
    }

    public void lambda$switchToSpeaker$88(Boolean bool, Boolean bool2) {
        updateOutputGainControlState();
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public void lambda$switchToSpeaker$89() {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        if ((!isBluetoothHeadsetConnected() || !hasEarpiece()) && !this.isHeadsetPlugged && !isSpeakerphoneOn()) {
            voipAudioManager.setSpeakerphoneOn(true);
            voipAudioManager.isBluetoothAndSpeakerOnAsync(new smf(this, (byte) 0));
        }
    }

    public void lambda$toggleSpeakerphoneOrShowRouteSheet$90(DialogInterface dialogInterface, int i) {
        if (getSharedInstance() == null) {
            return;
        }
        setAudioOutput(i);
    }

    public static void lambda$toggleSpeakerphoneOrShowRouteSheet$91(dz0 dz0Var, Integer num, DialogInterface dialogInterface) {
        for (int i = 0; i < dz0Var.y0.size(); i++) {
            int i2 = yle.d5;
            dz0Var.t0(i, yle.v0(null, i2, false), yle.v0(null, i2, false));
        }
        if (num != null) {
            int v0 = yle.v0(null, yle.e5, false);
            dz0Var.t0(num.intValue(), v0, v0);
        }
    }

    public void lambda$toggleSpeakerphoneOrShowRouteSheet$92(Boolean bool, Boolean bool2) {
        updateOutputGainControlState();
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public static void lambda$updateBluetoothHeadsetState$110(VoipAudioManager voipAudioManager) {
        try {
            voipAudioManager.startBluetooth();
        } catch (Throwable unused) {
        }
    }

    public void lambda$updateConnectionState$78(int i) {
        if (this.switchingStreamTimeoutRunnable == null) {
            return;
        }
        this.switchingStream = false;
        lambda$createGroupInstance$75(i, 0, true);
        this.switchingStreamTimeoutRunnable = null;
    }

    public void lambda$updateConnectionState$79() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        this.spPlayId = this.soundPool.play(this.spVoiceChatConnecting, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    public void lambda$updateConnectionState$80() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
            this.spPlayId = 0;
        }
    }

    public static void lambda$updateServerConfig$104(SharedPreferences sharedPreferences, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            String str = ((d0c) tLObject).data;
            Instance.setGlobalServerConfig(str);
            sharedPreferences.edit().putString("voip_server_config", str).commit();
        }
    }

    private void loadResources() {
        CallAudioDevice.setPlayoutUsage(2);
        Utilities.e.b(new emf(this, (byte) 19));
    }

    public void lambda$createGroupInstance$76(boolean z, boolean z2) {
        oe2 oe2Var;
        if (!z2 && !isRtmpStreamCall()) {
            if (z) {
                NativeInstance nativeInstance = this.tgVoip[0];
                if (this.broadcastListenerSession == null && nativeInstance != null && (oe2Var = this.groupCall) != null) {
                    y11 y11Var = new y11(this.currentAccount, oe2Var.h(oe2Var.a), getStreamDatacenterId(), nativeInstance, new ue8(this, oe2Var, nativeInstance, (byte) 21));
                    this.broadcastListenerSession = y11Var;
                    y11Var.b.post(new s9f(y11Var, org.telegram.messenger.a.o(), (byte) 6));
                    updateBroadcastVideoRequests();
                    y11 y11Var2 = this.broadcastListenerSession;
                    Handler handler = y11Var2.b;
                    p11 p11Var = y11Var2.d;
                    Objects.requireNonNull(p11Var);
                    handler.post(new y01(p11Var, (byte) 6));
                    return;
                }
                return;
            }
            stopBroadcastListenerSession();
        }
    }

    private void onTgVoipStop(Instance.FinalState finalState) {
        if (this.user != null && this.privateCall != null && finalState != null) {
            if (TextUtils.isEmpty(finalState.debugLog)) {
                try {
                    finalState.debugLog = getStringFromFile(ulf.e(String.valueOf(this.privateCall.id)));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            mk7 w1 = mk7.w1(this.currentAccount);
            VoIPDebugToSend voIPDebugToSend = w1.k1;
            if (voIPDebugToSend == null) {
                voIPDebugToSend = new VoIPDebugToSend(this.currentAccount);
                w1.k1 = voIPDebugToSend;
            }
            VoIPDebugToSend voIPDebugToSend2 = voIPDebugToSend;
            olc olcVar = this.privateCall;
            voIPDebugToSend2.push(olcVar.id, olcVar.access_hash, finalState, this.lastLogFilePath);
            this.lastLogFilePath = null;
            boolean z = this.needSendDebugLog;
            if (z) {
                w1.k1.done(this.privateCall.id, z);
                this.needSendDebugLog = false;
            }
        }
    }

    private void processAcceptedCall() {
        byte[] bArr;
        dispatchStateChanged(12);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.K();
        BigInteger bigInteger = new BigInteger(1, c0.y);
        BigInteger bigInteger2 = new BigInteger(1, this.privateCall.g_b);
        if (!Utilities.x(bigInteger2, bigInteger)) {
            if (z21.a) {
                ug4.l("stopping VoIP service, bad Ga and Gb");
            }
            callFailed();
            return;
        }
        byte[] byteArray = bigInteger2.modPow(new BigInteger(1, this.a_or_b), bigInteger).toByteArray();
        if (byteArray.length > 256) {
            bArr = new byte[256];
            System.arraycopy(byteArray, byteArray.length - 256, bArr, 0, 256);
        } else {
            if (byteArray.length < 256) {
                bArr = new byte[256];
                System.arraycopy(byteArray, 0, bArr, 256 - byteArray.length, byteArray.length);
                for (int i = 0; i < 256 - byteArray.length; i++) {
                    bArr[i] = 0;
                }
            }
            byte[] n = Utilities.n(byteArray);
            byte[] bArr2 = new byte[8];
            System.arraycopy(n, n.length - 8, bArr2, 0, 8);
            long g = Utilities.g(bArr2);
            this.authKey = byteArray;
            this.keyFingerprint = g;
            ?? tLMethod = new TLMethod();
            tLMethod.g_a = this.g_a;
            tLMethod.key_fingerprint = g;
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            olc olcVar = this.privateCall;
            tLObject.id = olcVar.id;
            tLObject.access_hash = olcVar.access_hash;
            ulc ulcVar = new ulc();
            tLMethod.protocol = ulcVar;
            ulcVar.max_layer = Instance.getConnectionMaxLayer();
            ulc ulcVar2 = tLMethod.protocol;
            ulcVar2.min_layer = 65;
            ulcVar2.udp_reflector = true;
            ulcVar2.udp_p2p = true;
            Collections.addAll(ulcVar2.library_versions, NativeInstance.getAllVersions());
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 4));
        }
        byteArray = bArr;
        byte[] n2 = Utilities.n(byteArray);
        byte[] bArr22 = new byte[8];
        System.arraycopy(n2, n2.length - 8, bArr22, 0, 8);
        long g2 = Utilities.g(bArr22);
        this.authKey = byteArray;
        this.keyFingerprint = g2;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.g_a = this.g_a;
        tLMethod2.key_fingerprint = g2;
        ?? tLObject2 = new TLObject();
        tLMethod2.peer = tLObject2;
        olc olcVar2 = this.privateCall;
        tLObject2.id = olcVar2.id;
        tLObject2.access_hash = olcVar2.access_hash;
        ulc ulcVar3 = new ulc();
        tLMethod2.protocol = ulcVar3;
        ulcVar3.max_layer = Instance.getConnectionMaxLayer();
        ulc ulcVar22 = tLMethod2.protocol;
        ulcVar22.min_layer = 65;
        ulcVar22.udp_reflector = true;
        ulcVar22.udp_p2p = true;
        Collections.addAll(ulcVar22.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new mmf(this, (byte) 4));
    }

    private void releaseRtmpStreamPlayer() {
        zff zffVar;
        p1a p1aVar = this.rtmpStreamPlayer;
        if (p1aVar != null) {
            q1a q1aVar = this.rtmpStreamVideoSinks;
            if (q1aVar != null) {
                zffVar = new zff(q1aVar, (byte) 14);
            } else {
                zffVar = null;
            }
            if (!p1aVar.b.post(new i1a(p1aVar, zffVar, (byte) 1)) && zffVar != null) {
                zffVar.run();
            }
            this.rtmpStreamPlayer = null;
            this.rtmpStreamVideoSinks = null;
        }
        this.rtmpStreamPlayerStarted = false;
        this.rtmpStreamRejoining = false;
    }

    public void removeIncomingVideoOutput(ProxyVideoSink proxyVideoSink) {
        if (proxyVideoSink.nativeInstance == Long.MIN_VALUE) {
            q1a q1aVar = this.rtmpStreamVideoSinks;
            if (q1aVar != null) {
                q1aVar.a.remove(proxyVideoSink);
            }
        } else {
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.removeIncomingVideoOutput(proxyVideoSink.nativeInstance);
            }
        }
        nm.h3(new emf(this, (byte) 17));
    }

    private void showIncomingNotification(java.lang.String r17, org.telegram.tgnet.TLObject r18, boolean r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPService.showIncomingNotification(java.lang.String, org.telegram.tgnet.TLObject, boolean, int):void");
    }

    private void showNotification(String str, Bitmap bitmap) {
        String str2;
        int i;
        int i2;
        Intent intent = new Intent(this, LaunchActivity.class);
        if (this.groupCall != null) {
            str2 = "voip_chat";
        } else {
            str2 = "voip";
        }
        Intent action = intent.setAction(str2);
        if (this.groupCall != null) {
            action.putExtra("currentAccount", this.currentAccount);
        }
        Notification.Builder contentIntent = new Notification.Builder(this).setContentText(str).setContentIntent(PendingIntent.getActivity(this, 50, action, 33554432));
        int i3 = 2131232843;
        if (isConference()) {
            contentIntent.setContentTitle(fj6.M0(2131742836, null));
            if (isMicMute()) {
                i3 = 2131232844;
            }
            contentIntent.setSmallIcon(i3);
        } else if (this.groupCall != null) {
            if (qe2.W(this.chat)) {
                i = 2131742705;
            } else {
                i = 2131742629;
            }
            contentIntent.setContentTitle(fj6.M0(i, null));
            if (isMicMute()) {
                i3 = 2131232844;
            }
            contentIntent.setSmallIcon(i3);
        } else {
            contentIntent.setContentTitle(fj6.M0(2131742675, null));
            contentIntent.setSmallIcon(2131230915);
            contentIntent.setOngoing(true);
        }
        Intent intent2 = new Intent(this, VoIPActionsReceiver.class);
        intent2.setAction(getPackageName() + ".END_CALL");
        if (isConference()) {
            contentIntent.addAction(2131231272, fj6.M0(2131742833, null), PendingIntent.getBroadcast(this, 0, intent2, 167772160));
        } else if (this.groupCall != null) {
            if (qe2.W(this.chat)) {
                i2 = 2131742881;
            } else {
                i2 = 2131742771;
            }
            contentIntent.addAction(2131231272, fj6.M0(i2, null), PendingIntent.getBroadcast(this, 0, intent2, 167772160));
        } else {
            contentIntent.addAction(2131231272, fj6.M0(2131742822, null), PendingIntent.getBroadcast(this, 0, intent2, 167772160));
        }
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(false);
        if (Build.VERSION.SDK_INT >= 26) {
            contentIntent.setColor(-14143951);
            contentIntent.setColorized(true);
            dz7.c();
            contentIntent.setChannelId(dz7.n0);
        } else {
            contentIntent.setColor(-13851168);
        }
        if (!isConference() && bitmap != null) {
            contentIntent.setLargeIcon(bitmap);
        }
        try {
            if (this.foregroundStarted && this.foregroundId != 201) {
                try {
                    stopForeground(true);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
            this.foregroundStarted = true;
            if (Build.VERSION.SDK_INT >= 33) {
                this.foregroundId = 201;
                Notification notification = contentIntent.getNotification();
                this.foregroundNotification = notification;
                int currentForegroundType = getCurrentForegroundType();
                this.lastForegroundType = currentForegroundType;
                startForeground(201, notification, currentForegroundType);
                return;
            }
            this.foregroundId = 201;
            Notification notification2 = contentIntent.getNotification();
            this.foregroundNotification = notification2;
            startForeground(201, notification2);
        } catch (Exception e2) {
            if (bitmap != null && (e2 instanceof IllegalArgumentException)) {
                showNotification(str, null);
            }
        }
    }

    private void startConferenceGroupCall(boolean z, int i, String str, boolean z2) {
        if (sharedInstance == this) {
            if (this.groupCallPeer == null) {
                this.groupCallPeer = mk7.q1(t9f.h(this.currentAccount).f());
            }
            if (z) {
                j5 a = j5.a(this.currentAccount);
                this.conference = new ConferenceCall(this.currentAccount, t9f.h(a.a).e()) {
                    {
                        VoIPService.this = this;
                    }

                    @Override
                    public void gotCallId(long j) {
                        for (int i2 = 0; i2 < 2; i2++) {
                            if (VoIPService.this.tgVoip[i2] != null) {
                                VoIPService.this.tgVoip[i2].setConferenceCallId(j);
                            }
                        }
                    }
                };
                this.chat = null;
                oe2 oe2Var = new oe2();
                this.groupCall = oe2Var;
                oe2Var.b = new TLObject();
                oe2 oe2Var2 = this.groupCall;
                r3c r3cVar = oe2Var2.b;
                r3cVar.participants_count = 0;
                r3cVar.version = 1;
                r3cVar.can_start_video = true;
                r3cVar.can_change_join_muted = true;
                r3cVar.rtmp_stream = this.isRtmpStream;
                oe2Var2.c = 0L;
                oe2Var2.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = Utilities.b.nextInt();
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new jmf(this, a, (byte) 2), 65536);
                return;
            }
            if (this.conference == null) {
                int i2 = this.currentAccount;
                ConferenceCall conferenceCall = new ConferenceCall(i2, t9f.h(i2).e()) {
                    {
                        VoIPService.this = this;
                    }

                    @Override
                    public void gotCallId(long j) {
                        for (int i3 = 0; i3 < 2; i3++) {
                            if (VoIPService.this.tgVoip[i3] != null) {
                                VoIPService.this.tgVoip[i3].setConferenceCallId(j);
                            }
                        }
                    }
                };
                this.conference = conferenceCall;
                conferenceCall.inputGroupCall = this.joinConference;
            }
            if (this.groupCall == null) {
                oe2 oe2Var3 = new oe2();
                this.groupCall = oe2Var3;
                oe2Var3.a = true;
                oe2Var3.b = new TLObject();
                r3c r3cVar2 = this.groupCall.b;
                r3cVar2.participants_count = 0;
                r3cVar2.version = 1;
                r3cVar2.can_start_video = true;
                r3cVar2.can_change_join_muted = true;
                r3cVar2.rtmp_stream = this.isRtmpStream;
                if (this.joinConference instanceof b7c) {
                    r3cVar2.invite_link = "https://t.me/call/" + this.joinConference.slug;
                }
                oe2 oe2Var4 = this.groupCall;
                oe2Var4.c = 0L;
                oe2Var4.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                r3c r3cVar3 = this.joinConferenceCall;
                if (r3cVar3 != null) {
                    this.conference.groupCall = r3cVar3;
                    this.groupCall.w(j5.a(this.currentAccount), this.joinConferenceCall);
                    this.joinConferenceCall = null;
                }
            }
            if (this.conference.groupCall == null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.call = this.joinConference;
                tLMethod2.limit = 10;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new zi7(this, i, str, (byte) 13));
            } else if (str == null) {
                configureDeviceForCall();
                showNotification();
                nm.h3(new uua((byte) 18));
                if (this.convertingVoip != null && this.isPrivateScreencast) {
                    long[] jArr = this.captureDevice;
                    jArr[1] = jArr[0];
                    jArr[0] = 0;
                    setVideoState(true, this.videoState[0]);
                    setVideoState(false, 0);
                    this.videoState[0] = 0;
                }
                createFirstGroupInstance();
                long[] jArr2 = this.inviteUsers;
                if (jArr2 != null) {
                    for (long j : jArr2) {
                        this.groupCall.a(j);
                    }
                }
                jlf jlfVar = jlf.p1;
                if (jlfVar != null) {
                    jlfVar.d();
                }
                og5.O0(LaunchActivity.N1, j5.a(t9f.w0), null, null, false, null);
            } else if (getSharedInstance() != null) {
                if (this.groupCall != null || this.conference != null) {
                    dispatchStateChanged(1);
                    if (z21.a) {
                        ug4.b("initital source = " + i);
                    }
                    tt1 tt1Var = new tt1(this, str, i, z, (byte) 11);
                    if (z2) {
                        this.conference.reset();
                    }
                    this.conference.requestLastBlock(new lkf(this, tt1Var, (byte) 5));
                }
            }
        }
    }

    private void startConnectingSound() {
        Utilities.e.b(new emf(this, (byte) 29));
    }

    private void startGroupCall(int i, String str, boolean z) {
        if (sharedInstance == this) {
            boolean z2 = false;
            if (this.createGroupCall) {
                oe2 oe2Var = new oe2();
                this.groupCall = oe2Var;
                oe2Var.b = new TLObject();
                oe2 oe2Var2 = this.groupCall;
                r3c r3cVar = oe2Var2.b;
                r3cVar.participants_count = 0;
                r3cVar.version = 1;
                r3cVar.can_start_video = true;
                r3cVar.can_change_join_muted = true;
                r3cVar.rtmp_stream = this.isRtmpStream;
                oe2Var2.c = this.chat.id;
                oe2Var2.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.o1(this.chat);
                tLMethod.random_id = Utilities.b.nextInt();
                int i2 = this.scheduleDate;
                if (i2 != 0) {
                    tLMethod.schedule_date = i2;
                    tLMethod.flags |= 2;
                }
                tLMethod.rtmp_stream = this.isRtmpStream;
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 5), 65536);
                this.createGroupCall = false;
            } else if (str == null) {
                if (this.groupCall == null && this.chat != null) {
                    oe2 i1 = mk7.w1(this.currentAccount).i1(this.chat.id, false, null);
                    this.groupCall = i1;
                    if (i1 != null) {
                        i1.y(this.groupCallPeer);
                    }
                }
                configureDeviceForCall();
                showNotification();
                nm.h3(new uua((byte) 20));
                createFirstGroupInstance();
            } else if (getSharedInstance() != null && this.groupCall != null) {
                dispatchStateChanged(1);
                if (z21.a) {
                    ug4.b("initital source = " + i);
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.muted = this.micMute;
                if (this.videoState[0] != 2) {
                    z2 = true;
                }
                tLMethod2.video_stopped = z2;
                oe2 oe2Var3 = this.groupCall;
                tLMethod2.call = oe2Var3.h(oe2Var3.a);
                ?? tLObject = new TLObject();
                tLMethod2.params = tLObject;
                tLObject.data = str;
                if (!TextUtils.isEmpty(this.joinHash)) {
                    tLMethod2.invite_hash = this.joinHash;
                    tLMethod2.flags |= 2;
                }
                g8c g8cVar = this.groupCallPeer;
                if (g8cVar != null) {
                    tLMethod2.join_as = g8cVar;
                } else {
                    ?? tLObject2 = new TLObject();
                    tLMethod2.join_as = tLObject2;
                    tLObject2.user_id = t9f.h(j5.a(this.currentAccount).a).e();
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new ie5(this, i, z, (byte) 2));
            }
        }
    }

    private void startGroupCheckShortpoll() {
        oe2 oe2Var;
        r3c r3cVar;
        if (this.shortPollRunnable == null && sharedInstance != null && (oe2Var = this.groupCall) != null) {
            int[] iArr = this.mySource;
            if (iArr[0] != 0 || iArr[1] != 0 || ((r3cVar = oe2Var.b) != null && r3cVar.rtmp_stream)) {
                emf emfVar = new emf(this, (byte) 27);
                this.shortPollRunnable = emfVar;
                nm.i3(emfVar, 4000L);
            }
        }
    }

    private void startOutgoingCall() {
        CallConnection callConnection;
        if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null) {
            callConnection.setDialing();
        }
        configureDeviceForCall();
        showNotification();
        startConnectingSound();
        dispatchStateChanged(14);
        nm.h3(new uua((byte) 19));
        Utilities.b.nextBytes(new byte[256]);
        ?? tLMethod = new TLMethod();
        tLMethod.random_length = 256;
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.K();
        tLMethod.version = c0.x;
        this.callReqId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new umf(this, c0, (byte) 0), 65536);
    }

    private void startRatingActivity() {
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, VoIPFeedbackActivity.class).putExtra("call_id", this.privateCall.id).putExtra("call_access_hash", this.privateCall.access_hash).putExtra("call_video", this.privateCall.video).putExtra("account", this.currentAccount).addFlags(805306368), 33554432).send();
        } catch (Exception e) {
            if (z21.a) {
                ug4.e("Error starting incall activity", e);
            }
        }
    }

    public void startRinging() {
        CallConnection callConnection;
        if (this.currentState != 15) {
            if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null) {
                callConnection.setRinging();
            }
            if (z21.a) {
                nu8.r(this.privateCall.id, new StringBuilder("starting ringing for call "));
            }
            dispatchStateChanged(15);
            boolean z = this.notificationsDisabled;
            k2d k2dVar = this.user;
            if (!z) {
                showIncomingNotification(jx2.m(0, k2dVar.first_name, k2dVar.last_name), this.user, this.privateCall.video, 0);
                if (z21.a) {
                    ug4.b("Showing incoming call notification");
                    return;
                }
                return;
            }
            startRingtoneAndVibration(k2dVar.id);
            if (z21.a) {
                ug4.b("Starting incall activity for incoming call");
            }
            try {
                PendingIntent.getActivity(this, 12345, new Intent(this, LaunchActivity.class).setAction("voip"), 33554432).send();
            } catch (Exception e) {
                if (z21.a) {
                    ug4.e("Error starting incall activity", e);
                }
            }
        }
    }

    public void startRingtoneAndVibration(long r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPService.startRingtoneAndVibration(long):void");
    }

    private void startRtmpStreamPlayer() {
        p1a rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer != null) {
            Handler handler = rtmpStreamPlayer.b;
            if (!this.rtmpStreamPlayerStarted) {
                this.rtmpStreamPlayerStarted = true;
                handler.post(new k0a(rtmpStreamPlayer, (byte) 3));
            } else if (this.rtmpStreamRejoining) {
                this.rtmpStreamRejoining = false;
                p11 p11Var = rtmpStreamPlayer.e;
                Objects.requireNonNull(p11Var);
                handler.post(new y01(p11Var, (byte) 7));
            }
        }
    }

    private void startScreenCapture(int i, String str) {
        if (getSharedInstance() != null && this.groupCall != null) {
            this.mySource[1] = 0;
            ?? tLMethod = new TLMethod();
            oe2 oe2Var = this.groupCall;
            tLMethod.call = oe2Var.h(oe2Var.a);
            ?? tLObject = new TLObject();
            tLMethod.params = tLObject;
            tLObject.data = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new j32(this, i, (byte) 9));
        }
    }

    private void stopBroadcastListenerSession() {
        y11 y11Var = this.broadcastListenerSession;
        if (y11Var != null) {
            y11Var.k();
            this.broadcastListenerSession = null;
        }
        this.broadcastListenerRejoining = false;
    }

    public void updateBluetoothHeadsetState(boolean z) {
        if (z != this.isBtHeadsetConnected) {
            if (z21.a) {
                ug4.b("updateBluetoothHeadsetState: " + z);
            }
            this.isBtHeadsetConnected = z;
            AudioManager audioManager = (AudioManager) getSystemService("audio");
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            int i = 0;
            if (z && !isRinging() && this.currentState != 0) {
                if (this.bluetoothScoActive) {
                    if (z21.a) {
                        ug4.b("SCO already active, setting audio routing");
                    }
                    if (!hasRtmpStream()) {
                        audioManager.setSpeakerphoneOn(false);
                        voipAudioManager.setBluetoothOn(true);
                    }
                } else {
                    if (z21.a) {
                        ug4.b("startBluetoothSco");
                    }
                    if (!hasRtmpStream()) {
                        this.needSwitchToBluetoothAfterScoActivates = true;
                        nm.i3(new zff(voipAudioManager, (byte) 15), 500L);
                    }
                }
            } else {
                this.bluetoothScoActive = false;
                this.bluetoothScoConnecting = false;
                voipAudioManager.setBluetoothOn(false);
            }
            ArrayList<StateListener> arrayList = this.stateListeners;
            int size = arrayList.size();
            while (i < size) {
                StateListener stateListener = arrayList.get(i);
                i++;
                stateListener.onAudioSettingsChanged();
            }
        }
    }

    public void updateBroadcastVideoRequests() {
        int i;
        if (this.broadcastListenerSession == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.remoteSinks.keySet()) {
            if (!"unified".equals(str)) {
                Integer num = this.broadcastVideoCeilings.get(str);
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = 1;
                }
                arrayList.add(new m11(str, i));
            }
        }
        y11 y11Var = this.broadcastListenerSession;
        y11Var.getClass();
        y11Var.b.post(new j20(y11Var, new ArrayList(arrayList), (byte) 28));
    }

    public void lambda$createGroupInstance$75(int i, int i2, boolean z) {
        int i3;
        if (i == 0) {
            if (i2 != 1 && !this.switchingStream) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            dispatchStateChanged(i3);
            if (this.switchingStream && (i2 == 0 || (i2 == 1 && z))) {
                gmf gmfVar = new gmf(this, i, (byte) 5);
                this.switchingStreamTimeoutRunnable = gmfVar;
                nm.i3(gmfVar, 3000L);
            }
            if (i2 == 0) {
                startGroupCheckShortpoll();
                if (this.playedConnectedSound && this.spPlayId == 0 && !this.switchingStream && !this.switchingAccount) {
                    Utilities.e.b(new zmf(this, (byte) 1));
                    return;
                }
                return;
            }
            cancelGroupCheckShortPoll();
            if (!z) {
                this.switchingStream = false;
                this.switchingAccount = false;
            }
            Runnable runnable = this.switchingStreamTimeoutRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.switchingStreamTimeoutRunnable = null;
            }
            if (this.playedConnectedSound) {
                Utilities.e.b(new zmf(this, (byte) 2));
                Runnable runnable2 = this.connectingSoundRunnable;
                if (runnable2 != null) {
                    nm.r(runnable2);
                    this.connectingSoundRunnable = null;
                }
            } else {
                playConnectedSound();
            }
            if (!this.wasConnected) {
                this.wasConnected = true;
                if (this.reconnectScreenCapture) {
                    createGroupInstance(1, false, true);
                    this.reconnectScreenCapture = false;
                }
                NativeInstance nativeInstance = this.tgVoip[0];
                if (nativeInstance != null && !this.micMute) {
                    nativeInstance.setMuteMicrophone(false);
                }
                setParticipantsVolume();
            }
        }
    }

    public void updateNetworkType() {
        p1a p1aVar = this.rtmpStreamPlayer;
        if (p1aVar != null) {
            p1aVar.k(org.telegram.messenger.a.o());
        }
        y11 y11Var = this.broadcastListenerSession;
        if (y11Var != null) {
            y11Var.b.post(new s9f(y11Var, org.telegram.messenger.a.o(), (byte) 6));
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance != null) {
            if (!nativeInstance.isGroup()) {
                this.tgVoip[0].setNetworkType(getNetworkType());
                return;
            }
            return;
        }
        this.lastNetInfo = getActiveNetworkInfo();
    }

    private void updateServerConfig() {
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).d4;
        Instance.setGlobalServerConfig(sharedPreferences.getString("voip_server_config", "{}"));
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new r0e((byte) 5), new dra(sharedPreferences, (byte) 23));
    }

    public void updateTrafficStats(NativeInstance nativeInstance, Instance.TrafficStats trafficStats) {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        if (nativeInstance != null) {
            if (trafficStats == null) {
                trafficStats = nativeInstance.getTrafficStats();
            }
            if (trafficStats != null) {
                long j5 = trafficStats.bytesSentWifi;
                Instance.TrafficStats trafficStats2 = this.prevTrafficStats;
                if (trafficStats2 != null) {
                    j = trafficStats2.bytesSentWifi;
                } else {
                    j = 0;
                }
                long j6 = j5 - j;
                long j7 = trafficStats.bytesReceivedWifi;
                if (trafficStats2 != null) {
                    j2 = trafficStats2.bytesReceivedWifi;
                } else {
                    j2 = 0;
                }
                long j8 = j7 - j2;
                long j9 = trafficStats.bytesSentMobile;
                if (trafficStats2 != null) {
                    j3 = trafficStats2.bytesSentMobile;
                } else {
                    j3 = 0;
                }
                long j10 = j9 - j3;
                long j11 = trafficStats.bytesReceivedMobile;
                if (trafficStats2 != null) {
                    j4 = trafficStats2.bytesReceivedMobile;
                } else {
                    j4 = 0;
                }
                long j12 = j11 - j4;
                this.prevTrafficStats = trafficStats;
                if (j6 > 0) {
                    ubb.c(this.currentAccount).h(1, 0, j6);
                }
                if (j8 > 0) {
                    ubb.c(this.currentAccount).f(1, 0, j8);
                }
                int i2 = 2;
                if (j10 > 0) {
                    ubb c = ubb.c(this.currentAccount);
                    NetworkInfo networkInfo = this.lastNetInfo;
                    if (networkInfo != null && networkInfo.isRoaming()) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    c.h(i, 0, j10);
                }
                if (j12 > 0) {
                    ubb c2 = ubb.c(this.currentAccount);
                    NetworkInfo networkInfo2 = this.lastNetInfo;
                    if (networkInfo2 == null || !networkInfo2.isRoaming()) {
                        i2 = 0;
                    }
                    c2.f(i2, 0, j12);
                }
            }
        }
    }

    @Override
    public void acceptIncomingCall() {
        updateCurrentForegroundType();
        mk7.w1(this.currentAccount).f4 = false;
        stopRinging();
        showNotification();
        configureDeviceForCall();
        startConnectingSound();
        dispatchStateChanged(12);
        nm.h3(new uua((byte) 23));
        cn7 c0 = cn7.c0(this.currentAccount);
        ?? tLMethod = new TLMethod();
        tLMethod.random_length = 256;
        c0.K();
        tLMethod.version = c0.x;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new umf(this, c0, (byte) 1));
    }

    public void addExtraLocalSink(VideoSink videoSink) {
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (proxyVideoSink != null) {
            proxyVideoSink.addExtra(videoSink);
        }
    }

    public boolean addExtraRemoteSink(u3c u3cVar, boolean z, VideoSink videoSink) {
        String str;
        if (z) {
            str = u3cVar.presentationEndpoint;
        } else {
            str = u3cVar.videoEndpoint;
        }
        if (str == null || (this.tgVoip[0] == null && !isRtmpStreamCall())) {
            return false;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink == null) {
            proxyVideoSink = addRemoteSink(u3cVar, z, null, null);
        }
        if (proxyVideoSink == null) {
            return false;
        }
        proxyVideoSink.addExtra(videoSink);
        return true;
    }

    public ProxyVideoSink addRemoteSink(u3c u3cVar, boolean z, VideoSink videoSink, VideoSink videoSink2) {
        String str;
        v3c v3cVar;
        if (this.tgVoip[0] != null || isRtmpStreamCall()) {
            if (z) {
                str = u3cVar.presentationEndpoint;
            } else {
                str = u3cVar.videoEndpoint;
            }
            String str2 = str;
            if (str2 == null) {
                return null;
            }
            ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str2);
            if (proxyVideoSink != null) {
                if (proxyVideoSink.target != videoSink) {
                    if (proxyVideoSink.hasExtras()) {
                        proxyVideoSink.setTarget(videoSink);
                        if (videoSink2 != null) {
                            proxyVideoSink.setBackground(videoSink2);
                        }
                    }
                }
                return proxyVideoSink;
            }
            proxyVideoSink = this.proxyVideoSinkLruCache.remove(str2);
            if (proxyVideoSink == null) {
                proxyVideoSink = new ProxyVideoSink();
            }
            ProxyVideoSink proxyVideoSink2 = proxyVideoSink;
            if (videoSink != null) {
                proxyVideoSink2.setTarget(videoSink);
            }
            if (videoSink2 != null) {
                proxyVideoSink2.setBackground(videoSink2);
            }
            this.remoteSinks.put(str2, proxyVideoSink2);
            if (z) {
                v3cVar = u3cVar.presentation;
            } else {
                v3cVar = u3cVar.video;
            }
            proxyVideoSink2.nativeInstance = addIncomingVideoOutput(str2, v3cVar, proxyVideoSink2, gj3.n(u3cVar.peer));
            return proxyVideoSink2;
        }
        return null;
    }

    public void callFailedFromConnectionService() {
        if (this.isOutgoing) {
            callFailed("ERROR_CONNECTION_SERVICE");
        } else {
            hangUp();
        }
    }

    public void checkVideoFrame(u3c u3cVar, boolean z) {
        String str;
        if (z) {
            str = u3cVar.presentationEndpoint;
        } else {
            str = u3cVar.videoEndpoint;
        }
        if (str != null) {
            if (z) {
                if (u3cVar.hasPresentationFrame != 0) {
                    return;
                }
            } else if (u3cVar.hasCameraFrame != 0) {
                return;
            }
            if (this.proxyVideoSinkLruCache.get(str) == null && (this.remoteSinks.get(str) == null || this.waitingFrameParticipant.get(str) != null)) {
                if (this.waitingFrameParticipant.containsKey(str)) {
                    this.waitingFrameParticipant.put(str, u3cVar);
                    if (z) {
                        u3cVar.hasPresentationFrame = 1;
                        return;
                    } else {
                        u3cVar.hasCameraFrame = 1;
                        return;
                    }
                }
                if (z) {
                    u3cVar.hasPresentationFrame = 1;
                } else {
                    u3cVar.hasCameraFrame = 1;
                }
                this.waitingFrameParticipant.put(str, u3cVar);
                addRemoteSink(u3cVar, z, new AnonymousClass5(str, z), null);
            } else if (z) {
                u3cVar.hasPresentationFrame = 2;
            } else {
                u3cVar.hasCameraFrame = 2;
            }
        }
    }

    public void clearCamera() {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance != null) {
            nativeInstance.clearVideoCapturer();
        }
        long j = this.captureDevice[0];
        if (j != 0) {
            NativeInstance.destroyVideoCapturer(j);
            this.captureDevice[0] = 0;
        }
    }

    public void clearRemoteSinks() {
        this.proxyVideoSinkLruCache.evictAll();
    }

    public void convertToConferenceCall(boolean z, HashSet<Long> hashSet) {
        long j;
        k2d k2dVar = this.user;
        if (k2dVar != null) {
            j = k2dVar.id;
        } else {
            j = 0;
        }
        this.convertingFromCallWithUserId = j;
        this.inviteUsersToConferenceVideo = z;
        this.inviteUsersToConference = hashSet;
        stopRinging();
        detachSignalingTarget();
        NativeInstance[] nativeInstanceArr = this.tgVoip;
        NativeInstance nativeInstance = nativeInstanceArr[0];
        if (nativeInstance != null) {
            this.prevTrafficStats = null;
            this.convertingVoip = nativeInstance;
            nativeInstanceArr[0] = null;
        }
        nm.h3(new emf(this, (byte) 16));
    }

    public void createCaptureDevice(boolean z) {
        ?? r2;
        flf flfVar;
        if (z) {
            this.gotMediaProjection = true;
            updateCurrentForegroundType();
            r2 = 2;
        } else {
            r2 = this.isFrontFaceCamera;
        }
        if (this.groupCall == null) {
            if (!this.isPrivateScreencast && z) {
                setVideoState(false, 0);
            }
            this.isPrivateScreencast = z;
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.clearVideoCapturer();
            }
            long j = this.captureDevice[0];
            if (j != 0) {
                NativeInstance.destroyVideoCapturer(j);
                this.captureDevice[0] = 0;
            }
        }
        if (z) {
            if (this.groupCall != null) {
                long[] jArr = this.captureDevice;
                if (jArr[z ? 1 : 0] == 0) {
                    jArr[z ? 1 : 0] = NativeInstance.createVideoCapturer(this.localSink[z ? 1 : 0], r2);
                    createGroupInstance(1, false, true);
                    setVideoState(true, 2);
                    ex7.f(j5.a(this.currentAccount).a).k(ex7.A2, new Object[0]);
                    return;
                }
                return;
            }
            requestVideoCall(true);
            setVideoState(true, 2);
            jlf jlfVar = jlf.p1;
            if (jlfVar != null && (flfVar = jlfVar.r0) != null) {
                flfVar.a(true, true);
                return;
            }
            return;
        }
        long[] jArr2 = this.captureDevice;
        long j2 = jArr2[z ? 1 : 0];
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i != 0 || this.tgVoip[z ? 1 : 0] == null) {
            NativeInstance nativeInstance2 = this.tgVoip[z ? 1 : 0];
            if (nativeInstance2 != null && i != 0) {
                nativeInstance2.activateVideoCapturer(j2);
            }
            jArr2 = this.captureDevice;
            if (jArr2[z ? 1 : 0] != 0) {
                return;
            }
        }
        jArr2[z ? 1 : 0] = NativeInstance.createVideoCapturer(this.localSink[z ? 1 : 0], r2);
    }

    public void declineIncomingCall(int i, Runnable runnable) {
        long j;
        if (this.groupCall != null) {
            stopScreenCapture();
        }
        stopRinging();
        this.callDiscardReason = i;
        int i2 = this.currentState;
        if (i2 == 14) {
            Runnable runnable2 = this.delayedStartOutgoingCall;
            if (runnable2 != null) {
                nm.r(runnable2);
                callEnded();
                return;
            }
            dispatchStateChanged(10);
            this.endCallAfterRequest = true;
            nm.i3(new emf(this, (byte) 25), 5000L);
        } else if (i2 != 10 && i2 != 11) {
            dispatchStateChanged(10);
            if (this.privateCall == null) {
                this.onDestroyRunnable = runnable;
                callEnded();
                if (this.callReqId != 0) {
                    ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.callReqId, false);
                    this.callReqId = 0;
                    return;
                }
                return;
            }
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.peer = tLObject;
            olc olcVar = this.privateCall;
            tLObject.access_hash = olcVar.access_hash;
            tLObject.id = olcVar.id;
            tLMethod.duration = (int) (getCallDuration() / 1000);
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                j = nativeInstance.getPreferredRelayId();
            } else {
                j = 0;
            }
            tLMethod.connection_id = j;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            tLMethod.reason = new rlc((byte) 1);
                        } else {
                            ?? tLObject2 = new TLObject();
                            tLMethod.reason = tLObject2;
                            tLObject2.slug = "";
                        }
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 3), 65536);
            this.onDestroyRunnable = runnable;
            callEnded();
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.J2) {
            callEnded();
        }
    }

    public void editCallMember(TLObject tLObject, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Runnable runnable) {
        g8c g8cVar;
        if (tLObject != null && this.groupCall != null) {
            ?? tLMethod = new TLMethod();
            oe2 oe2Var = this.groupCall;
            tLMethod.call = oe2Var.h(oe2Var.a);
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                if (faf.D(k2dVar) && (g8cVar = this.groupCallPeer) != null) {
                    tLMethod.participant = g8cVar;
                } else {
                    tLMethod.participant = mk7.q1(k2dVar);
                    if (z21.a) {
                        StringBuilder sb = new StringBuilder("edit group call part id = ");
                        sb.append(tLMethod.participant.user_id);
                        sb.append(" access_hash = ");
                        nu8.r(tLMethod.participant.user_id, sb);
                    }
                }
            } else if (tLObject instanceof bxb) {
                tLMethod.participant = mk7.o1((bxb) tLObject);
                if (z21.a) {
                    StringBuilder sb2 = new StringBuilder("edit group call part id = ");
                    g8c g8cVar2 = tLMethod.participant;
                    long j = g8cVar2.chat_id;
                    if (j == 0) {
                        j = g8cVar2.channel_id;
                    }
                    sb2.append(j);
                    sb2.append(" access_hash = ");
                    nu8.r(tLMethod.participant.access_hash, sb2);
                }
            }
            if (bool != null) {
                tLMethod.muted = bool.booleanValue();
                tLMethod.flags |= 1;
            }
            if (num != null) {
                tLMethod.volume = num.intValue();
                tLMethod.flags |= 2;
            }
            if (bool3 != null) {
                tLMethod.raise_hand = bool3.booleanValue();
                tLMethod.flags |= 4;
            }
            if (bool2 != null) {
                tLMethod.video_stopped = bool2.booleanValue();
                tLMethod.flags |= 8;
            }
            if (z21.a) {
                h50.q(tLMethod.flags, new StringBuilder("edit group call flags = "));
            }
            int i = this.currentAccount;
            ConnectionsManager.getInstance(j5.a(i).a).sendRequest(tLMethod, new zi7(this, i, runnable, (byte) 14));
        }
    }

    public void forceRating() {
        this.forceRating = true;
    }

    public int getAccount() {
        return this.currentAccount;
    }

    @Override
    public long getCallDuration() {
        if (this.callStartTime == 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.callStartTime;
    }

    public long getCallID() {
        olc olcVar = this.privateCall;
        if (olcVar != null) {
            return olcVar.id;
        }
        return 0L;
    }

    @Override
    public int getCallState() {
        return this.currentState;
    }

    public long getCallerId() {
        k2d k2dVar = this.user;
        if (k2dVar != null) {
            return k2dVar.id;
        }
        bxb bxbVar = this.chat;
        if (bxbVar != null) {
            return -bxbVar.id;
        }
        return 0L;
    }

    public bxb getChat() {
        return this.chat;
    }

    public CallConnection getConnectionAndStartCall() {
        if (this.systemCallConnection == null) {
            if (z21.a) {
                ug4.b("creating call connection");
            }
            CallConnection callConnection = new CallConnection();
            this.systemCallConnection = callConnection;
            callConnection.setInitializing();
            if (this.isOutgoing) {
                emf emfVar = new emf(this, (byte) 6);
                this.delayedStartOutgoingCall = emfVar;
                nm.i3(emfVar, 2000L);
            }
            CallConnection callConnection2 = this.systemCallConnection;
            callConnection2.setAddress(Uri.fromParts("tel", "+99084" + this.user.id, null), 1);
            CallConnection callConnection3 = this.systemCallConnection;
            k2d k2dVar = this.user;
            callConnection3.setCallerDisplayName(jx2.m(0, k2dVar.first_name, k2dVar.last_name), 1);
        }
        return this.systemCallConnection;
    }

    public int getCurrentAudioRoute() {
        if (USE_CONNECTION_SERVICE) {
            CallConnection callConnection = this.systemCallConnection;
            if (callConnection != null && callConnection.getCallAudioState() != null) {
                int route = this.systemCallConnection.getCallAudioState().getRoute();
                if (route != 1) {
                    if (route == 2) {
                        return 2;
                    }
                    if (route != 4) {
                        if (route == 8) {
                            return 1;
                        }
                    }
                }
                return 0;
            }
            return this.audioRouteToSet;
        } else if (this.audioConfigured) {
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (voipAudioManager.isBluetoothOn()) {
                return 2;
            }
            if (!voipAudioManager.isSpeakerphoneOn()) {
                return 0;
            }
            return 1;
        } else {
            return this.audioRouteToSet;
        }
    }

    public String getDebugString() {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance != null) {
            return nativeInstance.getDebugInfo();
        }
        return "";
    }

    public byte[] getEncryptionKey() {
        return this.authKey;
    }

    public byte[] getGA() {
        return this.g_a;
    }

    @Override
    public r3c getGroupCall() {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            return oe2Var.b;
        }
        return null;
    }

    public CountDownLatch getGroupCallBottomSheetLatch() {
        return this.groupCallBottomSheetLatch;
    }

    public long getGroupCallID() {
        r3c r3cVar;
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null && (r3cVar = oe2Var.b) != null) {
            return r3cVar.id;
        }
        return 0L;
    }

    public g8c getGroupCallPeer() {
        return this.groupCallPeer;
    }

    @Override
    public ArrayList<u3c> getGroupParticipants() {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            return oe2Var.e;
        }
        return null;
    }

    public String getLastError() {
        return this.lastError;
    }

    @Override
    public olc getPrivateCall() {
        return this.privateCall;
    }

    public int getRemoteAudioState() {
        return this.remoteAudioState;
    }

    public int getRemoteVideoState() {
        return this.remoteVideoState;
    }

    public long getSelfId() {
        g8c g8cVar = this.groupCallPeer;
        if (g8cVar == null) {
            return t9f.h(this.currentAccount).n;
        }
        if (g8cVar instanceof q8c) {
            return g8cVar.user_id;
        }
        if (g8cVar instanceof i8c) {
            return -g8cVar.channel_id;
        }
        return -g8cVar.chat_id;
    }

    public String getTitle() {
        k2d k2dVar = this.user;
        if (k2dVar != null) {
            return jx2.m(0, k2dVar.first_name, k2dVar.last_name);
        }
        bxb bxbVar = this.chat;
        if (bxbVar != null) {
            return bxbVar.title;
        }
        return "";
    }

    @Override
    public k2d getUser() {
        return this.user;
    }

    public int getVideoState(boolean z) {
        return this.videoState[z ? 1 : 0];
    }

    public void handleNotificationAction(Intent intent) {
        if ((getPackageName() + ".END_CALL").equals(intent.getAction())) {
            stopForeground(true);
            hangUp();
            return;
        }
        if ((getPackageName() + ".DECLINE_CALL").equals(intent.getAction())) {
            stopForeground(true);
            declineIncomingCall(4, null);
            return;
        }
        if ((getPackageName() + ".ANSWER_CALL").equals(intent.getAction())) {
            acceptIncomingCallFromNotification();
        }
    }

    public void hangUp(int i, Runnable runnable) {
        int i2;
        dxb P0;
        int i3 = this.currentState;
        if (i3 != 16 && (i3 != 13 || !this.isOutgoing)) {
            i2 = 1;
        } else {
            i2 = 3;
        }
        declineIncomingCall(i2, runnable);
        if (this.groupCall != null && i != 2) {
            if (i == 1) {
                if (this.chat != null && (P0 = mk7.w1(this.currentAccount).P0(this.chat.id)) != null) {
                    P0.flags &= -2097153;
                    P0.call = null;
                    ex7.f(this.currentAccount).k(ex7.x2, Long.valueOf(this.chat.id), Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
                }
                ?? tLMethod = new TLMethod();
                oe2 oe2Var = this.groupCall;
                tLMethod.call = oe2Var.h(oe2Var.a);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 7));
                return;
            }
            ?? tLMethod2 = new TLMethod();
            oe2 oe2Var2 = this.groupCall;
            tLMethod2.call = oe2Var2.h(oe2Var2.a);
            tLMethod2.source = this.mySource[0];
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new mmf(this, (byte) 8));
        }
    }

    public boolean hasEarpiece() {
        Boolean bool;
        CallConnection callConnection;
        if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null && callConnection.getCallAudioState() != null) {
            if ((this.systemCallConnection.getCallAudioState().getSupportedRouteMask() & 5) == 0) {
                return false;
            }
        } else if (((TelephonyManager) getSystemService("phone")).getPhoneType() == 0) {
            Boolean bool2 = this.mHasEarpiece;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            try {
                Method method = AudioManager.class.getMethod("getDevicesForStream", Integer.TYPE);
                int i = AudioManager.class.getField("DEVICE_OUT_EARPIECE").getInt(null);
                if ((((Integer) method.invoke((AudioManager) getSystemService("audio"), 0)).intValue() & i) == i) {
                    bool = Boolean.TRUE;
                    this.mHasEarpiece = bool;
                } else {
                    bool = Boolean.FALSE;
                    this.mHasEarpiece = bool;
                }
            } catch (Throwable th) {
                if (z21.a) {
                    ug4.e("Error while checking earpiece! ", th);
                }
                bool = Boolean.TRUE;
                this.mHasEarpiece = bool;
            }
            return bool.booleanValue();
        }
        return true;
    }

    public boolean hasRate() {
        if (!this.needRateCall && !this.forceRating) {
            return false;
        }
        return true;
    }

    public boolean hasVideoCapturer() {
        if (this.captureDevice[0] == 0) {
            return false;
        }
        return true;
    }

    public boolean isBluetoothHeadsetConnected() {
        CallConnection callConnection;
        if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null && callConnection.getCallAudioState() != null) {
            if ((this.systemCallConnection.getCallAudioState().getSupportedRouteMask() & 2) != 0) {
                return true;
            }
            return false;
        }
        return this.isBtHeadsetConnected;
    }

    public boolean isBluetoothOn() {
        return VoipAudioManager.get().isBluetoothOn();
    }

    public boolean isBluetoothWillOn() {
        return this.needSwitchToBluetoothAfterScoActivates;
    }

    @Override
    public boolean isCallingVideo() {
        olc olcVar = this.privateCall;
        if (olcVar != null) {
            return olcVar.video;
        }
        return false;
    }

    @Override
    public boolean isConference() {
        if (this.joinConference == null && this.conference == null) {
            return false;
        }
        return true;
    }

    public boolean isConverting() {
        if (this.convertingVoip != null) {
            return true;
        }
        return false;
    }

    public boolean isFrontFaceCamera() {
        return this.isFrontFaceCamera;
    }

    public boolean isFullscreen(u3c u3cVar, boolean z) {
        String str;
        if (this.currentBackgroundSink[z ? 1 : 0] != null) {
            String str2 = this.currentBackgroundEndpointId[z ? 1 : 0];
            if (z) {
                str = u3cVar.presentationEndpoint;
            } else {
                str = u3cVar.videoEndpoint;
            }
            if (TextUtils.equals(str2, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isHangingUp() {
        if (this.currentState == 10) {
            return true;
        }
        return false;
    }

    public boolean isHeadsetPlugged() {
        return this.isHeadsetPlugged;
    }

    public boolean isJoined() {
        int i = this.currentState;
        if (i != 1 && i != 6) {
            return true;
        }
        return false;
    }

    public boolean isMicMute() {
        return this.micMute;
    }

    @Override
    public boolean isOutgoing() {
        return this.isOutgoing;
    }

    public boolean isScreencast() {
        return this.isPrivateScreencast;
    }

    public boolean isSpeakerphoneOn() {
        CallConnection callConnection;
        boolean z = USE_CONNECTION_SERVICE;
        if (z && (callConnection = this.systemCallConnection) != null && callConnection.getCallAudioState() != null) {
            int route = this.systemCallConnection.getCallAudioState().getRoute();
            if (hasEarpiece()) {
                if (route != 8) {
                    return false;
                }
                return true;
            } else if (route != 2) {
                return false;
            } else {
                return true;
            }
        } else if (this.audioConfigured && !z) {
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (hasEarpiece()) {
                return voipAudioManager.isSpeakerphoneOn();
            }
            return voipAudioManager.isBluetoothOn();
        } else {
            return this.speakerphoneStateToSet;
        }
    }

    public boolean isSwitchingCamera() {
        return this.switchingCamera;
    }

    public boolean isSwitchingStream() {
        return this.switchingStream;
    }

    public boolean isVideoAvailable() {
        return this.isVideoAvailable;
    }

    public void migrateToChat(bxb bxbVar) {
        this.chat = bxbVar;
    }

    public boolean mutedByAdmin() {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            u3c u3cVar = (u3c) oe2Var.d.f(getSelfId());
            if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, this.chat)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public void onAudioFocusChange(int i) {
        if (i == 1) {
            this.hasAudioFocus = true;
        } else {
            this.hasAudioFocus = false;
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCallUpdated(defpackage.olc r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPService.onCallUpdated(olc):void");
    }

    public void onCameraFirstFrameAvailable() {
        for (int i = 0; i < this.stateListeners.size(); i++) {
            this.stateListeners.get(i).onCameraFirstFrameAvailable();
        }
    }

    public void onConnectionStateChanged(int i, boolean z) {
        nm.h3(new gmf(this, i, (byte) 2));
    }

    @Override
    public void onCreate() {
        int i;
        BluetoothAdapter bluetoothAdapter;
        super.onCreate();
        if (z21.a) {
            ug4.b("=============== VoIPService STARTING ===============");
        }
        try {
            AudioManager audioManager = (AudioManager) getSystemService("audio");
            if (audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER") != null) {
                Instance.setBufferSize(Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER")));
            } else {
                Instance.setBufferSize(AudioTrack.getMinBufferSize(48000, 4, 2) / 2);
            }
            PowerManager.WakeLock newWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, "telegram-voip");
            this.cpuWakelock = newWakeLock;
            newWakeLock.acquire();
            if (audioManager.isBluetoothScoAvailableOffCall()) {
                bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
            } else {
                bluetoothAdapter = null;
            }
            this.btAdapter = bluetoothAdapter;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (!USE_CONNECTION_SERVICE) {
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                if (this.btAdapter != null) {
                    intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                    intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                }
                intentFilter.addAction("android.intent.action.PHONE_STATE");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
            }
            registerReceiver(this.receiver, intentFilter);
            fetchBluetoothDeviceName();
            if (this.audioDeviceCallback == null) {
                this.audioDeviceCallback = new AudioDeviceCallback() {
                    {
                        VoIPService.this = this;
                    }

                    @Override
                    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                        VoIPService.this.checkUpdateBluetoothHeadset();
                    }

                    @Override
                    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                        VoIPService.this.checkUpdateBluetoothHeadset();
                    }
                };
            }
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null) {
                audioManager.registerAudioDeviceCallback(audioDeviceCallback, new Handler(Looper.getMainLooper()));
            }
            if (Build.VERSION.SDK_INT >= 31 && this.communicationDeviceListener == null) {
                AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = new AudioManager.OnCommunicationDeviceChangedListener() {
                    @Override
                    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
                        VoIPService.this.lambda$onCreate$105(audioDeviceInfo);
                    }
                };
                this.communicationDeviceListener = onCommunicationDeviceChangedListener;
                audioManager.addOnCommunicationDeviceChangedListener(new lc((byte) 0), onCommunicationDeviceChangedListener);
            }
            audioManager.registerMediaButtonEventReceiver(new ComponentName(this, VoIPMediaButtonReceiver.class));
            checkUpdateBluetoothHeadset();
        } catch (Exception e) {
            if (z21.a) {
                ug4.e("error initializing voip controller", e);
            }
            callFailed();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            if (callIShouldHavePutIntoIntent != null) {
                dz7.c();
                sh4.t();
                Notification.Builder showWhen = new Notification.Builder(this, dz7.n0).setContentTitle(fj6.M0(2131742675, null)).setShowWhen(false);
                if (this.groupCall != null) {
                    if (isMicMute()) {
                        i = 2131232844;
                    } else {
                        i = 2131232843;
                    }
                    showWhen.setSmallIcon(i);
                } else {
                    showWhen.setSmallIcon(2131230915);
                }
                this.foregroundStarted = true;
                if (i2 >= 33) {
                    this.foregroundId = 201;
                    Notification build = showWhen.build();
                    this.foregroundNotification = build;
                    int currentForegroundType = getCurrentForegroundType();
                    this.lastForegroundType = currentForegroundType;
                    startForeground(201, build, currentForegroundType);
                    return;
                }
                this.foregroundId = 201;
                Notification build2 = showWhen.build();
                this.foregroundNotification = build2;
                startForeground(201, build2);
                return;
            }
            dz7.c();
            sh4.t();
            Notification.Builder showWhen2 = new Notification.Builder(this, dz7.n0).setContentTitle(fj6.M0(2131742900, null)).setShowWhen(false);
            showWhen2.setSmallIcon(2131230915);
            this.foregroundStarted = true;
            if (i2 >= 33) {
                this.foregroundId = 201;
                Notification build3 = showWhen2.build();
                this.foregroundNotification = build3;
                int currentForegroundType2 = getCurrentForegroundType();
                this.lastForegroundType = currentForegroundType2;
                startForeground(201, build3, currentForegroundType2);
                return;
            }
            this.foregroundId = 201;
            Notification build4 = showWhen2.build();
            this.foregroundNotification = build4;
            startForeground(201, build4);
        }
    }

    @Override
    public void onDestroy() {
        if (z21.a) {
            ug4.b("=============== VoIPService STOPPING ===============");
        }
        stopForeground(true);
        stopRinging();
        if (this.currentAccount >= 0) {
            if (org.telegram.messenger.a.x || !org.telegram.messenger.a.w) {
                mk7.w1(this.currentAccount).f4 = false;
            }
            ex7.f(this.currentAccount).n(this, ex7.J2);
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        if (sensorManager.getDefaultSensor(8) != null) {
            sensorManager.unregisterListener(this);
        }
        PowerManager.WakeLock wakeLock = this.proximityWakelock;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.proximityWakelock.release();
        }
        if (this.updateNotificationRunnable != null) {
            Utilities.e.a(this.updateNotificationRunnable);
            this.updateNotificationRunnable = null;
        }
        Runnable runnable = this.switchingStreamTimeoutRunnable;
        if (runnable != null) {
            nm.r(runnable);
            this.switchingStreamTimeoutRunnable = null;
        }
        unregisterReceiver(this.receiver);
        Runnable runnable2 = this.timeoutRunnable;
        if (runnable2 != null) {
            nm.r(runnable2);
            this.timeoutRunnable = null;
        }
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            conferenceCall.destroy();
        }
        super.onDestroy();
        sharedInstance = null;
        ug4.d("(5) set sharedInstance = null");
        Arrays.fill(this.mySource, 0);
        cancelGroupCheckShortPoll();
        nm.h3(new uua((byte) 21));
        detachSignalingTarget();
        if (this.tgVoip[0] != null) {
            ubb c = ubb.c(this.currentAccount);
            int statsNetworkType = getStatsNetworkType();
            int[] iArr = c.n;
            iArr[statsNetworkType] = iArr[statsNetworkType] + (((int) (getCallDuration() / 1000)) % 5);
            c.m();
            onTgVoipPreStop();
            if (this.tgVoip[0].isGroup()) {
                NativeInstance nativeInstance = this.tgVoip[0];
                stopBroadcastListenerSession();
                js3 js3Var = Utilities.e;
                Objects.requireNonNull(nativeInstance);
                js3Var.b(new a0a(nativeInstance, (byte) 1));
                releaseRtmpStreamPlayer();
            } else {
                NativeInstance.setOwnAudioLevelMeter(false);
                Instance.FinalState stop = this.tgVoip[0].stop();
                updateTrafficStats(this.tgVoip[0], stop.trafficStats);
                onTgVoipStop(stop);
            }
            this.prevTrafficStats = null;
            this.callStartTime = 0L;
            this.tgVoip[0] = null;
            Instance.destroyInstance();
        } else {
            releaseRtmpStreamPlayer();
        }
        destroyConverting();
        NativeInstance nativeInstance2 = this.tgVoip[1];
        if (nativeInstance2 != null) {
            Utilities.e.b(new a0a(nativeInstance2, (byte) 1));
            this.tgVoip[1] = null;
        }
        int i = 0;
        while (true) {
            long[] jArr = this.captureDevice;
            if (i >= jArr.length) {
                break;
            }
            long j = jArr[i];
            if (j != 0) {
                NativeInstance.destroyVideoCapturer(j);
                this.captureDevice[i] = 0;
            }
            i++;
        }
        this.cpuWakelock.release();
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        if (!this.playingSound) {
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (!USE_CONNECTION_SERVICE) {
                if (this.isBtHeadsetConnected || this.bluetoothScoActive || this.bluetoothScoConnecting) {
                    voipAudioManager.stopBluetooth();
                    voipAudioManager.setBluetoothOn(false);
                    voipAudioManager.setSpeakerphoneOn(false);
                    this.bluetoothScoActive = false;
                    this.bluetoothScoConnecting = false;
                }
                if (this.onDestroyRunnable == null) {
                    js3 js3Var2 = Utilities.e;
                    wmf wmfVar = new wmf(audioManager, (byte) 0);
                    setModeRunnable = wmfVar;
                    js3Var2.b(wmfVar);
                }
                audioManager.abandonAudioFocus(this);
            }
            try {
                audioManager.unregisterMediaButtonEventReceiver(new ComponentName(this, VoIPMediaButtonReceiver.class));
            } catch (Exception e) {
                ug4.g(e, true);
            }
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null) {
                audioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
            }
            AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = this.communicationDeviceListener;
            if (onCommunicationDeviceChangedListener != null) {
                audioManager.removeOnCommunicationDeviceChangedListener(onCommunicationDeviceChangedListener);
                this.communicationDeviceListener = null;
            }
            Utilities.e.b(new emf(this, (byte) 28));
        }
        if (this.hasAudioFocus) {
            audioManager.abandonAudioFocus(this);
        }
        if (USE_CONNECTION_SERVICE) {
            if (!this.didDeleteConnectionServiceContact) {
                jx2.r(this.currentAccount).h();
            }
            CallConnection callConnection = this.systemCallConnection;
            if (callConnection != null && !this.playingSound) {
                callConnection.destroy();
            }
        }
        ulf.a = SystemClock.elapsedRealtime();
        setSinks(null, null);
        Runnable runnable3 = this.onDestroyRunnable;
        if (runnable3 != null) {
            runnable3.run();
        }
        int i2 = this.currentAccount;
        if (i2 >= 0) {
            ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            if (qe2.T(this.chat)) {
                mk7.w1(this.currentAccount).o5(this.chat, this.classGuid, true, null);
            }
        }
    }

    public void onGroupCallParticipantsUpdate(fyc fycVar) {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null && oe2Var.b.id == fycVar.call.id) {
            oe2Var.l.clear();
            this.groupCall.m.clear();
            if (this.conference != null) {
                this.groupCall.q(fycVar, false);
                this.conference.updateParticipants(this.groupCall.e, true);
                for (int i = 0; i < this.stateListeners.size(); i++) {
                    this.stateListeners.get(i).onStateChanged(getCallState());
                }
                oe2 oe2Var2 = this.groupCall;
                oe2Var2.l.addAll(this.conference.getShadyLeftParticipants(oe2Var2.e));
                oe2 oe2Var3 = this.groupCall;
                oe2Var3.m.addAll(this.conference.getShadyJoiningParticipants(oe2Var3.e));
                ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
            }
            long selfId = getSelfId();
            int size = fycVar.participants.size();
            for (int i2 = 0; i2 < size; i2++) {
                u3c u3cVar = fycVar.participants.get(i2);
                if (u3cVar.left) {
                    int i3 = u3cVar.source;
                    if (i3 != 0 && i3 == this.mySource[0]) {
                        int i4 = 0;
                        for (int i5 = 0; i5 < size; i5++) {
                            u3c u3cVar2 = fycVar.participants.get(i5);
                            if (u3cVar2.self || u3cVar2.source == this.mySource[0]) {
                                i4++;
                            }
                        }
                        if (i4 > 1) {
                            hangUp(2);
                            return;
                        }
                    }
                } else if (dc7.G1(u3cVar.peer) != selfId) {
                    continue;
                } else {
                    int i6 = u3cVar.source;
                    int i7 = this.mySource[0];
                    if (i6 != i7 && i7 != 0 && i6 != 0) {
                        if (z21.a) {
                            StringBuilder sb = new StringBuilder("source mismatch my = ");
                            sb.append(this.mySource[0]);
                            sb.append(" psrc = ");
                            h50.q(u3cVar.source, sb);
                        }
                        hangUp(2);
                        return;
                    }
                    if (qe2.T(this.chat) && this.currentGroupModeStreaming && u3cVar.can_self_unmute) {
                        this.switchingStream = true;
                        createGroupInstance(0, false, true);
                    }
                    if (u3cVar.muted) {
                        setMicMute(true, false, false);
                    }
                }
            }
        }
    }

    public void onGroupCallUpdated(defpackage.r3c r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPService.onGroupCallUpdated(r3c):void");
    }

    public void onMediaButtonEvent(KeyEvent keyEvent) {
        if (keyEvent != null) {
            if ((keyEvent.getKeyCode() == 79 || keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 85) && keyEvent.getAction() == 1) {
                if (this.currentState == 15) {
                    acceptIncomingCall();
                } else {
                    setMicMute(!isMicMute(), false, true);
                }
            }
        }
    }

    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        boolean z;
        this.lastSensorEvent = sensorEvent;
        if (!this.unmutedByHold && this.remoteVideoState != 2 && this.videoState[0] != 2 && sensorEvent.sensor.getType() == 8) {
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (this.audioRouteToSet == 0 && !this.isHeadsetPlugged && !voipAudioManager.isSpeakerphoneOn()) {
                if (!isBluetoothHeadsetConnected() || !voipAudioManager.isBluetoothOn()) {
                    if (sensorEvent.values[0] < Math.min(sensorEvent.sensor.getMaximumRange(), 3.0f)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    checkIsNear(z);
                    ex7.e().k(ex7.P5, Boolean.valueOf(z));
                }
            }
        }
    }

    public void onSignalBarCountChanged(int i) {
        nm.h3(new gmf(this, i, (byte) 1));
    }

    public void onSignalingData(nzc nzcVar) {
        synchronized (this.signalingLock) {
            NativeInstance nativeInstance = this.signalingTarget;
            if (nativeInstance != null) {
                if (this.signalingTargetCallId == nzcVar.phone_call_id) {
                    nativeInstance.onSignalingDataReceive(nzcVar.data);
                }
                return;
            }
            if (this.pendingSignalingData.size() < 256) {
                this.pendingSignalingData.add(nzcVar);
            }
        }
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        String str;
        if (sharedInstance != null) {
            if (z21.a) {
                ug4.d("Tried to start the VoIP service when it's already started");
            }
            return 2;
        }
        int intExtra = intent.getIntExtra("account", -1);
        this.currentAccount = intExtra;
        if (intExtra != -1) {
            this.classGuid = ConnectionsManager.generateClassGuid();
            OpusDred.prefetch(this.currentAccount);
            long longExtra = intent.getLongExtra("user_id", 0L);
            long longExtra2 = intent.getLongExtra("chat_id", 0L);
            this.createGroupCall = intent.getBooleanExtra("createGroupCall", false);
            byte[] byteArrayExtra = intent.getByteArrayExtra("joinConference");
            if (byteArrayExtra != null) {
                SerializedData serializedData = new SerializedData(byteArrayExtra);
                this.joinConference = y6c.a(serializedData, serializedData.readInt32(true), true);
            }
            if (intent.hasExtra("mute_on_start")) {
                this.muteOnStart = Boolean.valueOf(intent.getBooleanExtra("mute_on_start", false));
            }
            byte[] byteArrayExtra2 = intent.getByteArrayExtra("joinConferenceCall");
            if (byteArrayExtra2 != null) {
                SerializedData serializedData2 = new SerializedData(byteArrayExtra2);
                this.joinConferenceCall = r3c.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
            }
            this.inviteUsers = intent.getLongArrayExtra("inviteUsers");
            this.hasFewPeers = intent.getBooleanExtra("hasFewPeers", false);
            this.isRtmpStream = intent.getBooleanExtra("isRtmpStream", false);
            this.joinHash = intent.getStringExtra("hash");
            long longExtra3 = intent.getLongExtra("peerChannelId", 0L);
            long longExtra4 = intent.getLongExtra("peerChatId", 0L);
            long longExtra5 = intent.getLongExtra("peerUserId", 0L);
            if (longExtra4 != 0) {
                ?? tLObject = new TLObject();
                this.groupCallPeer = tLObject;
                tLObject.chat_id = longExtra4;
                tLObject.access_hash = intent.getLongExtra("peerAccessHash", 0L);
            } else if (longExtra3 != 0) {
                ?? tLObject2 = new TLObject();
                this.groupCallPeer = tLObject2;
                tLObject2.channel_id = longExtra3;
                tLObject2.access_hash = intent.getLongExtra("peerAccessHash", 0L);
            } else if (longExtra5 != 0) {
                ?? tLObject3 = new TLObject();
                this.groupCallPeer = tLObject3;
                tLObject3.user_id = longExtra5;
                tLObject3.access_hash = intent.getLongExtra("peerAccessHash", 0L);
            }
            this.scheduleDate = intent.getIntExtra("scheduleDate", 0);
            this.isOutgoing = intent.getBooleanExtra("is_outgoing", false);
            this.videoCall = intent.getBooleanExtra("video_call", false);
            this.isVideoAvailable = intent.getBooleanExtra("can_video_call", false);
            this.notificationsDisabled = intent.getBooleanExtra("notifications_disabled", false);
            this.instantAccept = intent.getBooleanExtra("accept", false);
            boolean booleanExtra = intent.getBooleanExtra("openFragment", false);
            if (longExtra != 0) {
                this.user = mk7.w1(this.currentAccount).b2(Long.valueOf(longExtra));
            }
            int i3 = (longExtra2 > 0L ? 1 : (longExtra2 == 0L ? 0 : -1));
            if (i3 != 0) {
                bxb O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(longExtra2));
                this.chat = O0;
                if (qe2.T(O0)) {
                    mk7.w1(this.currentAccount).o5(this.chat, this.classGuid, false, null);
                }
            }
            loadResources();
            int i4 = 0;
            while (true) {
                ProxyVideoSink[] proxyVideoSinkArr = this.localSink;
                if (i4 < proxyVideoSinkArr.length) {
                    proxyVideoSinkArr[i4] = new ProxyVideoSink();
                    this.remoteSink[i4] = new ProxyVideoSink();
                    i4++;
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
            }
            this.isHeadsetPlugged = ((AudioManager) getSystemService("audio")).isWiredHeadsetOn();
            if (this.chat != null && !this.createGroupCall && mk7.w1(this.currentAccount).i1(this.chat.id, false, null) == null) {
                ug4.l("VoIPService: trying to open group call without call " + this.chat.id);
                stopSelf();
                return 2;
            }
            if (this.videoCall) {
                if (checkSelfPermission("android.permission.CAMERA") == 0) {
                    this.captureDevice[0] = NativeInstance.createVideoCapturer(this.localSink[0], this.isFrontFaceCamera ? 1 : 0);
                    int[] iArr = this.videoState;
                    if (i3 != 0) {
                        iArr[0] = 1;
                    } else {
                        iArr[0] = 2;
                    }
                } else {
                    this.videoState[0] = 1;
                }
                if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                    setAudioOutput(0);
                }
            }
            if (this.user == null && this.chat == null && this.joinConference == null) {
                if (z21.a) {
                    ug4.l("VoIPService: user == null AND chat == null");
                }
                stopSelf();
                return 2;
            }
            sharedInstance = this;
            ug4.d("(4) set sharedInstance = this");
            synchronized (sync) {
                if (setModeRunnable != null) {
                    Utilities.e.a(setModeRunnable);
                    setModeRunnable = null;
                }
            }
            VoIPGroupNotification.hide(this);
            if (this.joinConference != null) {
                if (!mk7.g1().getBoolean("callmiconstart", true)) {
                    this.micMute = true;
                } else if (!gyh.d("android.permission.RECORD_AUDIO")) {
                    this.micMute = true;
                    gyh.e(new String[]{"android.permission.RECORD_AUDIO"}, new a82(new fq9(this, (byte) 29), (byte) 3));
                }
                startConferenceGroupCall(false, 0, null, false);
                if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                    setAudioOutput(0);
                }
            } else if (this.isOutgoing) {
                if (this.user != null) {
                    dispatchStateChanged(14);
                    if (USE_CONNECTION_SERVICE) {
                        Bundle bundle = new Bundle();
                        Bundle bundle2 = new Bundle();
                        bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", addAccountToTelecomManager());
                        bundle2.putInt("call_type", 1);
                        bundle.putBundle("android.telecom.extra.OUTGOING_CALL_EXTRAS", bundle2);
                        jx2 r = jx2.r(this.currentAccount);
                        k2d k2dVar = this.user;
                        r.g(k2dVar.id, k2dVar.first_name, k2dVar.last_name);
                        ((TelecomManager) getSystemService("telecom")).placeCall(Uri.fromParts("tel", "+99084" + this.user.id, null), bundle);
                    } else {
                        emf emfVar = new emf(this, (byte) 22);
                        this.delayedStartOutgoingCall = emfVar;
                        nm.i3(emfVar, 2000L);
                    }
                } else {
                    this.micMute = true;
                    startGroupCall(0, null, false);
                    if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                        setAudioOutput(0);
                    }
                }
                if (intent.getBooleanExtra("start_incall_activity", false)) {
                    Intent intent2 = new Intent(this, LaunchActivity.class);
                    if (this.user != null) {
                        str = "voip";
                    } else {
                        str = "voip_chat";
                    }
                    Intent addFlags = intent2.setAction(str).addFlags(268435456);
                    if (this.chat != null) {
                        addFlags.putExtra("currentAccount", this.currentAccount);
                    }
                    startActivity(addFlags);
                }
            } else {
                ex7.e().k(ex7.F2, new Object[0]);
                olc olcVar = callIShouldHavePutIntoIntent;
                this.privateCall = olcVar;
                if (olcVar != null && olcVar.video) {
                    z = true;
                } else {
                    z = false;
                }
                this.videoCall = z;
                if (z) {
                    this.isVideoAvailable = true;
                    if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                        setAudioOutput(0);
                    }
                }
                callIShouldHavePutIntoIntent = null;
                ug4.d("(3) set VoIPService.callIShouldHavePutIntoIntent = null");
                if (this.instantAccept) {
                    this.instantAccept = false;
                    acceptIncomingCall();
                } else if (USE_CONNECTION_SERVICE) {
                    acknowledgeCall(false);
                    showNotification();
                } else {
                    acknowledgeCall(true);
                }
                if (booleanExtra) {
                    Activity X = nm.X(this);
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    if (X == null) {
                        X = nm.X(org.telegram.messenger.a.b);
                    }
                    if (X != null) {
                        jlf.n(X, this.currentAccount);
                    }
                }
            }
            initializeAccountRelatedThings();
            nm.h3(new emf(this, (byte) 23));
            return 2;
        }
        rfe.b("No account specified when starting VoIP service");
        return 0;
    }

    public void playAllowTalkSound() {
        Utilities.e.b(new emf(this, (byte) 5));
    }

    public void playConnectedSound() {
        Utilities.e.b(new zmf(this, (byte) 3));
        this.playedConnectedSound = true;
    }

    public void playStartRecordSound() {
        Utilities.e.b(new emf(this, (byte) 4));
    }

    public void processMessageUpdate(dc7 dc7Var) {
        TLRPC.Message message;
        ne2 ne2Var;
        boolean z;
        if (dc7Var != null && (message = dc7Var.k) != null && (message.action instanceof yec)) {
            long E0 = dc7.E0(message);
            int j1 = dc7Var.j1();
            yec yecVar = (yec) dc7Var.k.action;
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null && (ne2Var = (ne2) oe2Var.k.get(Long.valueOf(E0))) != null && ne2Var.a == j1) {
                if (!yecVar.missed && !yecVar.active) {
                    z = true;
                } else {
                    z = false;
                }
                if (ne2Var.a() != z) {
                    ne2Var.b = z;
                    this.groupCall.k.put(Long.valueOf(E0), ne2Var);
                    ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
                }
            }
        }
    }

    public void registerStateListener(StateListener stateListener) {
        if (!this.stateListeners.contains(stateListener)) {
            this.stateListeners.add(stateListener);
            int i = this.currentState;
            if (i != 0) {
                stateListener.onStateChanged(i);
            }
            int i2 = this.signalBarCount;
            if (i2 != 0) {
                stateListener.onSignalBarsCountChanged(i2);
            }
        }
    }

    public void removeExtraLocalSink(VideoSink videoSink) {
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (proxyVideoSink != null) {
            proxyVideoSink.removeExtra(videoSink);
        }
    }

    public void removeExtraRemoteSink(u3c u3cVar, boolean z, VideoSink videoSink) {
        String str;
        if (z) {
            str = u3cVar.presentationEndpoint;
        } else {
            str = u3cVar.videoEndpoint;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink != null) {
            proxyVideoSink.removeExtra(videoSink);
            if (proxyVideoSink.isUnused()) {
                this.remoteSinks.remove(str);
                removeIncomingVideoOutput(proxyVideoSink);
            }
        }
    }

    public void removeRemoteSink(u3c u3cVar, boolean z) {
        String str;
        if (z) {
            str = u3cVar.presentationEndpoint;
        } else {
            str = u3cVar.videoEndpoint;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink == null) {
            return;
        }
        if (proxyVideoSink.hasExtras()) {
            proxyVideoSink.setTarget(null);
            proxyVideoSink.setBackground(null);
            return;
        }
        this.remoteSinks.remove(str);
        removeIncomingVideoOutput(proxyVideoSink);
    }

    public void requestFullScreen(u3c u3cVar, boolean z, boolean z2) {
        String str;
        int i;
        if (z2) {
            str = u3cVar.presentationEndpoint;
        } else {
            str = u3cVar.videoEndpoint;
        }
        if (str != null) {
            if ("unified".equals(str) && isRtmpStreamCall()) {
                return;
            }
            HashMap<String, Integer> hashMap = this.broadcastVideoCeilings;
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            hashMap.put(str, Integer.valueOf(i));
            updateBroadcastVideoRequests();
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            if (z) {
                nativeInstanceArr[0].setVideoEndpointQuality(str, 2);
            } else {
                nativeInstanceArr[0].setVideoEndpointQuality(str, 1);
            }
        }
    }

    public void requestVideoCall(boolean z) {
        int i = 0;
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            return;
        }
        if (!z) {
            long j = this.captureDevice[0];
            if (j != 0) {
                nativeInstance.setupOutgoingVideoCreated(j);
                this.isPrivateScreencast = z;
            }
        }
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (z) {
            i = 2;
        } else if (this.isFrontFaceCamera) {
            i = 1;
        }
        nativeInstance.setupOutgoingVideo(proxyVideoSink, i);
        this.isPrivateScreencast = z;
    }

    public void sendCallRating(int i) {
        olc olcVar = this.privateCall;
        long j = olcVar.id;
        long j2 = olcVar.access_hash;
        int i2 = this.currentAccount;
        int i3 = t9f.w0;
        ?? tLMethod = new TLMethod();
        tLMethod.rating = i;
        tLMethod.comment = "";
        ?? tLObject = new TLObject();
        tLMethod.peer = tLObject;
        tLObject.access_hash = j2;
        tLObject.id = j;
        tLMethod.user_initiative = false;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new vx0(i3, (byte) 8));
    }

    public void setAudioOutput(int i) {
        CallConnection callConnection;
        if (z21.a) {
            ug4.b("setAudioOutput " + i);
        }
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        boolean z = USE_CONNECTION_SERVICE;
        int i2 = 0;
        if (z && (callConnection = this.systemCallConnection) != null) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        callConnection.setAudioRoute(2);
                    }
                } else {
                    callConnection.setAudioRoute(5);
                }
            } else {
                callConnection.setAudioRoute(8);
            }
        } else if (this.audioConfigured && !z) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        if (!this.bluetoothScoActive) {
                            this.needSwitchToBluetoothAfterScoActivates = true;
                            try {
                                voipAudioManager.startBluetooth();
                            } catch (Throwable th) {
                                ug4.g(th, true);
                            }
                        } else {
                            voipAudioManager.setBluetoothOn(true);
                            voipAudioManager.setSpeakerphoneOn(false);
                        }
                        this.audioRouteToSet = 2;
                    }
                } else {
                    this.needSwitchToBluetoothAfterScoActivates = false;
                    if (this.bluetoothScoActive || this.bluetoothScoConnecting) {
                        voipAudioManager.stopBluetooth();
                        this.bluetoothScoActive = false;
                        this.bluetoothScoConnecting = false;
                    }
                    voipAudioManager.setSpeakerphoneOn(false);
                    voipAudioManager.setBluetoothOn(false);
                    this.audioRouteToSet = 0;
                }
            } else {
                this.needSwitchToBluetoothAfterScoActivates = false;
                if (this.bluetoothScoActive || this.bluetoothScoConnecting) {
                    voipAudioManager.stopBluetooth();
                    this.bluetoothScoActive = false;
                    this.bluetoothScoConnecting = false;
                }
                voipAudioManager.setBluetoothOn(false);
                voipAudioManager.setSpeakerphoneOn(true);
                this.audioRouteToSet = 1;
            }
            updateOutputGainControlState();
        } else if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.audioRouteToSet = 2;
                    this.speakerphoneStateToSet = false;
                }
            } else {
                this.audioRouteToSet = 0;
                this.speakerphoneStateToSet = false;
            }
        } else {
            this.audioRouteToSet = 1;
            this.speakerphoneStateToSet = true;
        }
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        while (i2 < size) {
            StateListener stateListener = arrayList.get(i2);
            i2++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public void setAudioRoute(int i) {
        if (i == 1) {
            setAudioOutput(0);
        } else if (i == 0) {
            setAudioOutput(1);
        } else if (i == 2) {
            setAudioOutput(2);
        }
    }

    public void setBackgroundSinks(VideoSink videoSink, VideoSink videoSink2) {
        this.localSink[0].setBackground(videoSink);
        this.remoteSink[0].setBackground(videoSink2);
    }

    public void setGroupCallHash(String str) {
        if (this.currentGroupModeStreaming && !TextUtils.isEmpty(str) && !str.equals(this.joinHash)) {
            this.joinHash = str;
            createGroupInstance(0, false, true);
        }
    }

    public void setGroupCallPeer(g8c g8cVar) {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            this.groupCallPeer = g8cVar;
            oe2Var.y(g8cVar);
            dxb P0 = mk7.w1(this.currentAccount).P0(this.groupCall.c);
            if (P0 != null) {
                ukc ukcVar = this.groupCall.J;
                P0.groupcall_default_join_as = ukcVar;
                if (ukcVar != null) {
                    boolean z = P0 instanceof yxb;
                    int i = P0.flags;
                    if (z) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                } else {
                    boolean z2 = P0 instanceof yxb;
                    int i2 = P0.flags;
                    if (z2) {
                        P0.flags = i2 & (-32769);
                    } else {
                        P0.flags = i2 & (-67108865);
                    }
                }
            }
            createGroupInstance(0, true, true);
            if (this.videoState[1] == 2) {
                createGroupInstance(1, true, true);
            }
        }
    }

    public void setLocalSink(VideoSink videoSink, boolean z) {
        if (z) {
            return;
        }
        this.localSink[0].setTarget(videoSink);
    }

    public void setMicMute(boolean r10, boolean r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPService.setMicMute(boolean, boolean, boolean):void");
    }

    public void setNoiseSupressionEnabled(boolean z) {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            return;
        }
        nativeInstance.setNoiseSuppressionEnabled(z);
    }

    public void setParticipantVolume(u3c u3cVar, int i) {
        int i2;
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            p1a p1aVar = this.rtmpStreamPlayer;
            if (p1aVar != null) {
                p1aVar.b.post(new su(p1aVar, i / 10000.0f, (byte) 6));
                return;
            }
            return;
        }
        double d = i / 10000.0d;
        nativeInstance.setVolume(u3cVar.source, d);
        v3c v3cVar = u3cVar.presentation;
        if (v3cVar != null && (i2 = v3cVar.audio_source) != 0) {
            this.tgVoip[0].setVolume(i2, d);
        }
    }

    public void setParticipantsVolume() {
        if (this.tgVoip[0] != null) {
            int m = this.groupCall.d.m();
            for (int i = 0; i < m; i++) {
                u3c u3cVar = (u3c) this.groupCall.d.n(i);
                if (!u3cVar.self && u3cVar.source != 0 && (u3cVar.can_self_unmute || !u3cVar.muted)) {
                    if (u3cVar.muted_by_you) {
                        setParticipantVolume(u3cVar, 0);
                    } else {
                        setParticipantVolume(u3cVar, qe2.H(u3cVar));
                    }
                }
            }
        }
    }

    public void setRemoteSink(VideoSink videoSink, boolean z) {
        this.remoteSink[z ? 1 : 0].setTarget(videoSink);
    }

    public void setRtmpStreamVideoOutput(o1a o1aVar, Runnable runnable) {
        p1a rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (o1aVar == null) {
            o1aVar = this.rtmpStreamVideoSinks;
        }
        rtmpStreamPlayer.l(o1aVar, runnable);
    }

    public void setSinks(VideoSink videoSink, boolean z, VideoSink videoSink2) {
        ProxyVideoSink proxyVideoSink = this.localSink[z ? 1 : 0];
        ProxyVideoSink proxyVideoSink2 = this.remoteSink[z ? 1 : 0];
        if (proxyVideoSink != null) {
            proxyVideoSink.setTarget(videoSink);
        }
        if (proxyVideoSink2 != null) {
            proxyVideoSink2.setTarget(videoSink2);
        }
    }

    public void setSwitchingCamera(boolean z, boolean z2) {
        this.switchingCamera = z;
        if (!z) {
            this.isFrontFaceCamera = z2;
            for (int i = 0; i < this.stateListeners.size(); i++) {
                this.stateListeners.get(i).onCameraSwitch(this.isFrontFaceCamera);
            }
        }
    }

    public void setVideoState(boolean z, int i) {
        char c;
        int i2;
        boolean z2 = false;
        int i3 = 0;
        if (this.groupCall != null) {
            c = z ? 1 : 0;
        } else {
            c = 0;
        }
        NativeInstance nativeInstance = this.tgVoip[c];
        if (nativeInstance == null) {
            long[] jArr = this.captureDevice;
            long j = jArr[z ? 1 : 0];
            if (j != 0) {
                this.videoState[c] = i;
                NativeInstance.setVideoStateCapturer(j, i);
                return;
            } else if (i == 2 && (i2 = this.currentState) != 17 && i2 != 11) {
                ProxyVideoSink proxyVideoSink = this.localSink[c];
                if (z) {
                    i3 = 2;
                } else if (this.isFrontFaceCamera) {
                    i3 = 1;
                }
                jArr[z ? 1 : 0] = NativeInstance.createVideoCapturer(proxyVideoSink, i3);
                this.videoState[c] = 2;
                return;
            } else {
                return;
            }
        }
        this.videoState[c] = i;
        nativeInstance.setVideoState(i);
        long j2 = this.captureDevice[z ? 1 : 0];
        if (j2 != 0) {
            NativeInstance.setVideoStateCapturer(j2, this.videoState[c]);
        }
        if (!z) {
            if (this.groupCall != null) {
                k2d f = t9f.h(this.currentAccount).f();
                if (this.videoState[0] != 2) {
                    z2 = true;
                }
                editCallMember(f, null, Boolean.valueOf(z2), null, null, null);
            }
            checkIsNear();
        }
    }

    public void setupCaptureDevice(boolean z, boolean z2) {
        NativeInstance nativeInstance;
        if (!z) {
            long j = this.captureDevice[z ? 1 : 0];
            if (j != 0 && (nativeInstance = this.tgVoip[z ? 1 : 0]) != null) {
                nativeInstance.setupOutgoingVideoCreated(j);
                this.videoState[z ? 1 : 0] = 2;
            } else {
                return;
            }
        }
        boolean z3 = false;
        if (this.micMute == z2) {
            setMicMute(!z2, false, false);
            this.micSwitching = true;
        }
        if (this.groupCall != null) {
            k2d f = t9f.h(this.currentAccount).f();
            Boolean valueOf = Boolean.valueOf(!z2);
            if (this.videoState[0] != 2) {
                z3 = true;
            }
            editCallMember(f, valueOf, Boolean.valueOf(z3), null, null, new emf(this, (byte) 20));
        }
    }

    @Override
    public void stopRinging() {
        synchronized (sync) {
            MediaPlayer mediaPlayer = this.ringtonePlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.ringtonePlayer.release();
                this.ringtonePlayer = null;
            }
        }
        Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.cancel();
            this.vibrator = null;
        }
    }

    public void stopScreenCapture() {
        if (this.groupCall != null && this.videoState[1] == 2) {
            ?? tLMethod = new TLMethod();
            oe2 oe2Var = this.groupCall;
            tLMethod.call = oe2Var.h(oe2Var.a);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mmf(this, (byte) 6));
            NativeInstance nativeInstance = this.tgVoip[1];
            if (nativeInstance != null) {
                Utilities.e.b(new a0a(nativeInstance, (byte) 1));
            }
            this.mySource[1] = 0;
            this.tgVoip[1] = null;
            long j = this.captureDevice[1];
            if (j != 0) {
                NativeInstance.destroyVideoCapturer(j);
            }
            this.captureDevice[1] = 0;
            this.videoState[1] = 0;
            ex7.f(j5.a(this.currentAccount).a).k(ex7.A2, new Object[0]);
        }
    }

    public void swapSinks() {
        this.localSink[0].swap();
        this.remoteSink[0].swap();
    }

    public void switchCamera() {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance != null && nativeInstance.hasVideoCapturer() && !this.switchingCamera) {
            this.switchingCamera = true;
            this.tgVoip[0].switchCamera(!this.isFrontFaceCamera);
            return;
        }
        long j = this.captureDevice[0];
        if (j != 0 && !this.switchingCamera) {
            NativeInstance.switchCameraCapturer(j, !this.isFrontFaceCamera);
        }
    }

    public void switchToSpeaker() {
        nm.i3(new emf(this, (byte) 15), 500L);
    }

    public void toggleSpeakerphoneOrShowRouteSheet(Context context, boolean z, Integer num) {
        CallConnection callConnection;
        byte b;
        int i;
        int i2;
        int i3 = 2;
        int i4 = 0;
        if (isBluetoothHeadsetConnected() && hasEarpiece()) {
            dz0 h = y69.h(1, null, context, false);
            h.R = fj6.M0(2131742674, null);
            h.S = true;
            h.a0 = num;
            if (num != null) {
                b = 4;
            } else {
                b = 0;
            }
            h.Z = b;
            String M0 = fj6.M0(2131742909, null);
            if (this.isHeadsetPlugged) {
                i = 2131742911;
            } else {
                i = 2131742912;
            }
            String M02 = fj6.M0(i, null);
            String str = this.currentBluetoothDeviceName;
            if (str == null) {
                str = fj6.M0(2131742913, null);
            }
            CharSequence[] charSequenceArr = {M0, M02, str};
            if (this.isHeadsetPlugged) {
                i2 = 2131230924;
            } else {
                i2 = 2131232094;
            }
            s40 s40Var = new s40(this, (byte) 4);
            h.O = charSequenceArr;
            h.P = new int[]{2131232096, i2, 2131232093};
            h.N = s40Var;
            h.setOnShowListener(new b61(h, num, (byte) 1));
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    h.getWindow().setType(2038);
                } else {
                    h.getWindow().setType(2003);
                }
            }
            h.show();
            return;
        }
        boolean z2 = USE_CONNECTION_SERVICE;
        if (z2 && (callConnection = this.systemCallConnection) != null && callConnection.getCallAudioState() != null) {
            boolean hasEarpiece = hasEarpiece();
            CallConnection callConnection2 = this.systemCallConnection;
            int i5 = 5;
            if (hasEarpiece) {
                if (callConnection2.getCallAudioState().getRoute() != 8) {
                    i5 = 8;
                }
                callConnection2.setAudioRoute(i5);
            } else {
                if (callConnection2.getCallAudioState().getRoute() == 2) {
                    i3 = 5;
                }
                callConnection2.setAudioRoute(i3);
            }
        } else if (this.audioConfigured && !z2) {
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (hasEarpiece()) {
                voipAudioManager.setSpeakerphoneOn(!voipAudioManager.isSpeakerphoneOn());
            } else {
                voipAudioManager.setBluetoothOn(!voipAudioManager.isBluetoothOn());
            }
            voipAudioManager.isBluetoothAndSpeakerOnAsync(new smf(this, (byte) 1));
            return;
        } else {
            this.speakerphoneStateToSet = !this.speakerphoneStateToSet;
        }
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        while (i4 < size) {
            StateListener stateListener = arrayList.get(i4);
            i4++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public void unregisterStateListener(StateListener stateListener) {
        this.stateListeners.remove(stateListener);
    }

    public void updateCurrentForegroundType() {
        if (this.lastForegroundType != getCurrentForegroundType() && this.foregroundStarted) {
            int i = Build.VERSION.SDK_INT;
            int i2 = this.foregroundId;
            if (i >= 33) {
                Notification notification = this.foregroundNotification;
                int currentForegroundType = getCurrentForegroundType();
                this.lastForegroundType = currentForegroundType;
                startForeground(i2, notification, currentForegroundType);
                return;
            }
            startForeground(i2, this.foregroundNotification);
        }
    }

    public void updateOutputGainControlState() {
        hasRtmpStream();
    }

    public void setSinks(VideoSink videoSink, VideoSink videoSink2) {
        setSinks(videoSink, false, videoSink2);
    }

    private void onTgVoipPreStop() {
    }

    private int getCurrentForegroundType() {
        return getCurrentForegroundType(this, this.gotMediaProjection);
    }

    public static void lambda$createGroupInstance$71(TLObject tLObject, TLRPC.TL_error tL_error) {
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public void onSignalingData(byte[] bArr) {
        if (this.privateCall == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.peer = tLObject;
        olc olcVar = this.privateCall;
        tLObject.access_hash = olcVar.access_hash;
        tLObject.id = olcVar.id;
        tLMethod.data = bArr;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    private void checkIsNear() {
        if (this.remoteVideoState == 2 || this.videoState[0] == 2) {
            checkIsNear(false);
        }
    }

    public void hangUp() {
        hangUp(0, null);
    }

    public void hangUp(int i) {
        hangUp(i, null);
    }

    public void hangUp(Runnable runnable) {
        hangUp(0, runnable);
    }

    public void callFailed() {
        NativeInstance nativeInstance = this.tgVoip[0];
        callFailed(nativeInstance != null ? nativeInstance.getLastError() : "ERROR_UNKNOWN");
    }

    @Override
    public void declineIncomingCall() {
        declineIncomingCall(1, null);
    }

    public void toggleSpeakerphoneOrShowRouteSheet(Context context, boolean z) {
        toggleSpeakerphoneOrShowRouteSheet(context, z, null);
    }

    public void startRingtoneAndVibration() {
        if (this.startedRinging) {
            return;
        }
        startRingtoneAndVibration(this.user.id);
        this.startedRinging = true;
    }

    private void showNotification() {
        if (this.user != null) {
            showNotification(getTitle(), getRoundAvatarBitmap(this, this.currentAccount, this.user));
        } else {
            showNotification(getTitle(), getRoundAvatarBitmap(this, this.currentAccount, this.chat));
        }
    }
}
