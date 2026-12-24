package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_setPrivacy;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacyControlActivity;
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements f38, l06 {
    public yg0 A0;
    public zy2 B0;
    public TLRPC.PhotoSize C0;
    public TLRPC.Photo D0;
    public SpannableString E0;
    public boolean F0;
    public boolean G0;
    public final int H;
    public boolean H0;
    public final boolean[] I;
    public boolean I0;
    public final boolean[] J;
    public boolean J0;
    public final boolean[] K;
    public boolean K0;
    public ArrayList L;
    public boolean L0;
    public ArrayList M;
    public boolean M0;
    public byte N;
    public boolean N0;
    public byte O;
    public boolean O0;
    public long P;
    public boolean P0;
    public long Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public boolean S0;
    public int T;
    public int T0;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public r49 a;
    public int a0;
    public y4b b;
    public int b0;
    public uo9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public s49 d;
    public int d0;
    public ws5 e;
    public int e0;
    private int everybodyRow;
    public final int[] f;
    public int f0;
    public int g0;
    private int giftTypesHeaderRow;
    public byte h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public byte n;
    public int n0;
    private int nobodyRow;
    public int o0;
    public int p0;
    private int photoForRestRow;
    private int priceRow;
    public int q0;
    public final ArrayList r;
    public int r0;
    private int readRow;
    public final ArrayList s;
    public int s0;
    private int setBirthdayRow;
    private int showGiftIconRow;
    public int t0;
    public int u0;
    public int v0;
    public final boolean[] w;
    public int w0;
    public final boolean[] x;
    public final m06 x0;
    public final boolean[] y;
    public vj9 y0;
    public c5c z0;

    public PrivacyControlActivity(int i, boolean z) {
        super(null);
        TLRPC.PhotoSize y;
        this.f = new int[2];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new boolean[4];
        this.x = new boolean[4];
        this.y = new boolean[4];
        this.I = new boolean[4];
        this.J = new boolean[4];
        this.K = new boolean[4];
        this.Q = 10L;
        this.T0 = 4;
        this.H = i;
        if (z) {
            j03.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            m06 m06Var = new m06(0, true, true);
            this.x0 = m06Var;
            m06Var.a = this;
            m06Var.b = this;
            TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().n);
            if (uwc.s(b2) && (y = ok4.y(b2.fallback_photo.sizes, 1000, false, null, false)) != null) {
                this.C0 = y;
                this.D0 = b2.fallback_photo;
            }
        }
    }

    @Override
    public final boolean C() {
        return false;
    }

    public final void F0() {
        final AtomicInteger atomicInteger;
        char c = 0;
        boolean z = false;
        int i = this.H;
        if (i == 10) {
            boolean[] zArr = {true};
            if (this.N == 3) {
                ArrayList arrayList = this.r;
                Collections.sort(arrayList);
                Collections.sort(this.L);
                if (!arrayList.equals(this.L)) {
                    zArr[0] = false;
                    TLMethod_account_setPrivacy tLMethod_account_setPrivacy = new TLMethod_account_setPrivacy();
                    tLMethod_account_setPrivacy.key = new TLRPC.TL_inputPrivacyKeyNoPaidMessages();
                    tLMethod_account_setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                    if (this.N != 0 && this.L.size() > 0) {
                        TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                        TLRPC.TL_inputPrivacyValueAllowChatParticipants tL_inputPrivacyValueAllowChatParticipants = new TLRPC.TL_inputPrivacyValueAllowChatParticipants();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (km3.D(longValue)) {
                                TLRPC.User a2 = pq7.v1(this.currentAccount).a2(l);
                                if (a2 != null) {
                                    tL_inputPrivacyValueAllowUsers.users.add(pq7.v1(this.currentAccount).t1(a2));
                                }
                            } else {
                                tL_inputPrivacyValueAllowChatParticipants.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        tLMethod_account_setPrivacy.rules.add(tL_inputPrivacyValueAllowUsers);
                        tLMethod_account_setPrivacy.rules.add(tL_inputPrivacyValueAllowChatParticipants);
                    }
                    getConnectionsManager().sendRequest(tLMethod_account_setPrivacy, new al7(this, zArr, (byte) 13));
                }
            }
            TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings.settings = new TLRPC.TL_globalPrivacySettings();
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
            if (globalPrivacySettings != null) {
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = tLMethod_account_setGlobalPrivacySettings.settings;
                globalPrivacySettings2.flags = globalPrivacySettings.flags;
                globalPrivacySettings2.disallowed_stargifts = globalPrivacySettings.disallowed_stargifts;
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                globalPrivacySettings2.noncontact_peers_paid_stars = globalPrivacySettings.noncontact_peers_paid_stars;
                globalPrivacySettings2.keep_archived_folders = globalPrivacySettings.keep_archived_folders;
                globalPrivacySettings2.keep_archived_unmuted = globalPrivacySettings.keep_archived_unmuted;
                globalPrivacySettings2.hide_read_marks = globalPrivacySettings.hide_read_marks;
            }
            byte b = this.N;
            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = tLMethod_account_setGlobalPrivacySettings.settings;
            if (b == 3) {
                globalPrivacySettings3.flags |= 32;
                globalPrivacySettings3.noncontact_peers_paid_stars = this.Q;
                globalPrivacySettings3.new_noncontact_peers_require_premium = false;
            } else {
                globalPrivacySettings3.flags |= 32;
                globalPrivacySettings3.noncontact_peers_paid_stars = 0L;
                if (b == 2) {
                    z = true;
                }
                globalPrivacySettings3.new_noncontact_peers_require_premium = z;
            }
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings, new ww0(this, zArr, globalPrivacySettings, tLMethod_account_setGlobalPrivacySettings, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        TLMethod_account_setPrivacy tLMethod_account_setPrivacy2 = new TLMethod_account_setPrivacy();
        if (i == 6) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneNumber();
            if (this.N == 1) {
                TLMethod_account_setPrivacy tLMethod_account_setPrivacy3 = new TLMethod_account_setPrivacy();
                tLMethod_account_setPrivacy3.key = new TLRPC.TL_inputPrivacyKeyAddedByPhone();
                byte b2 = this.O;
                ArrayList<TLRPC.InputPrivacyRule> arrayList2 = tLMethod_account_setPrivacy3.rules;
                if (b2 == 0) {
                    arrayList2.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                } else {
                    arrayList2.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_setPrivacy3, new RequestDelegate(this) {
                    public final PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b3 = r5;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b3) {
                                            case 0:
                                                privacyControlActivity2.M0(tL_error2, tLObject2, atomicInteger4);
                                                return;
                                            default:
                                                privacyControlActivity2.N0(tL_error2, tLObject2, atomicInteger4);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b3 = r5;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b3) {
                                            case 0:
                                                privacyControlActivity22.M0(tL_error2, tLObject2, atomicInteger42);
                                                return;
                                            default:
                                                privacyControlActivity22.N0(tL_error2, tLObject2, atomicInteger42);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                }, 2);
            }
        } else if (i == 5) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyForwards();
        } else if (i == 4) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyProfilePhoto();
        } else if (i == 9) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyAbout();
        } else if (i == 14) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeySavedMusic();
        } else if (i == 3) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneP2P();
        } else if (i == 2) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneCall();
        } else if (i == 1) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyChatInvite();
        } else if (i == 8) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyVoiceMessages();
        } else if (i == 11) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyBirthday();
        } else if (i == 12) {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyStarGiftsAutoSave();
        } else {
            tLMethod_account_setPrivacy2.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
        }
        if (this.N != 0 && this.L.size() > 0) {
            TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers2 = new TLRPC.TL_inputPrivacyValueAllowUsers();
            TLRPC.TL_inputPrivacyValueAllowChatParticipants tL_inputPrivacyValueAllowChatParticipants2 = new TLRPC.TL_inputPrivacyValueAllowChatParticipants();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (km3.D(longValue2)) {
                    TLRPC.User a22 = pq7.v1(this.currentAccount).a2(l2);
                    if (a22 != null) {
                        tL_inputPrivacyValueAllowUsers2.users.add(pq7.v1(this.currentAccount).t1(a22));
                    }
                } else {
                    tL_inputPrivacyValueAllowChatParticipants2.chats.add(Long.valueOf(-longValue2));
                }
            }
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueAllowUsers2);
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueAllowChatParticipants2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = new TLRPC.TL_inputPrivacyValueDisallowUsers();
            TLRPC.TL_inputPrivacyValueDisallowChatParticipants tL_inputPrivacyValueDisallowChatParticipants = new TLRPC.TL_inputPrivacyValueDisallowChatParticipants();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (km3.D(longValue3)) {
                    TLRPC.User a23 = getMessagesController().a2(l3);
                    if (a23 != null) {
                        tL_inputPrivacyValueDisallowUsers.users.add(getMessagesController().t1(a23));
                    }
                } else {
                    tL_inputPrivacyValueDisallowChatParticipants.chats.add(Long.valueOf(-longValue3));
                }
            }
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueDisallowUsers);
            tLMethod_account_setPrivacy2.rules.add(tL_inputPrivacyValueDisallowChatParticipants);
        }
        byte b3 = this.N;
        if (b3 == 0) {
            tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
        } else if (b3 == 1) {
            tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueDisallowAll());
        } else if (b3 == 2) {
            tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
        }
        byte b4 = this.N;
        if (b4 != 0) {
            if (b4 != 2) {
                c = 1;
            }
            if (this.I[c]) {
                tLMethod_account_setPrivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowPremium());
            }
        }
        byte b5 = this.N;
        if (this.J[b5]) {
            ArrayList<TLRPC.InputPrivacyRule> arrayList3 = tLMethod_account_setPrivacy2.rules;
            if (b5 == 0) {
                arrayList3.add(new TLRPC.TL_inputPrivacyValueDisallowBots());
            } else {
                arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowBots());
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_setPrivacy2, new RequestDelegate(this) {
            public final PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (r3) {
                    case 0:
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b32 = r5;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b32) {
                                    case 0:
                                        privacyControlActivity22.M0(tL_error2, tLObject2, atomicInteger42);
                                        return;
                                    default:
                                        privacyControlActivity22.N0(tL_error2, tLObject2, atomicInteger42);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b32 = r5;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b32) {
                                    case 0:
                                        privacyControlActivity22.M0(tL_error2, tLObject2, atomicInteger42);
                                        return;
                                    default:
                                        privacyControlActivity22.N0(tL_error2, tLObject2, atomicInteger42);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }, 2);
        if (i == 0 && this.G0 != this.F0) {
            atomicInteger2.incrementAndGet();
            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings2 = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings2.settings = new TLRPC.TL_globalPrivacySettings();
            final TLRPC.GlobalPrivacySettings globalPrivacySettings4 = getContactsController().b0;
            TLRPC.GlobalPrivacySettings globalPrivacySettings5 = tLMethod_account_setGlobalPrivacySettings2.settings;
            globalPrivacySettings5.archive_and_mute_new_noncontact_peers = globalPrivacySettings4.archive_and_mute_new_noncontact_peers;
            globalPrivacySettings5.keep_archived_folders = globalPrivacySettings4.keep_archived_folders;
            globalPrivacySettings5.keep_archived_unmuted = globalPrivacySettings4.keep_archived_unmuted;
            globalPrivacySettings5.new_noncontact_peers_require_premium = globalPrivacySettings4.new_noncontact_peers_require_premium;
            globalPrivacySettings5.noncontact_peers_paid_stars = globalPrivacySettings4.noncontact_peers_paid_stars;
            globalPrivacySettings5.hide_read_marks = this.G0;
            globalPrivacySettings5.display_gifts_button = globalPrivacySettings4.display_gifts_button;
            atomicInteger = atomicInteger2;
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings2, new RequestDelegate(this) {
                public final PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (r5) {
                        case 0:
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings6 = globalPrivacySettings4;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings3 = tLMethod_account_setGlobalPrivacySettings2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            cn.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    TLRPC.UserFull b22;
                                    byte b6 = r5;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings4 = tLMethod_account_setGlobalPrivacySettings3;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings7 = globalPrivacySettings6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b6) {
                                        case 0:
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings4.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z2;
                                            globalPrivacySettings7.hide_read_marks = z2;
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (globalPrivacySettings7.display_gifts_button != tLMethod_account_setGlobalPrivacySettings4.settings.display_gifts_button && (b22 = privacyControlActivity2.getMessagesController().b2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                b22.display_gifts_button = tLMethod_account_setGlobalPrivacySettings4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().p2(b22, false);
                                            }
                                            boolean z3 = tLMethod_account_setGlobalPrivacySettings4.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z3;
                                            globalPrivacySettings7.display_gifts_button = z3;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = globalPrivacySettings7.disallowed_stargifts;
                                            if (disallowedGiftsSettings == null) {
                                                disallowedGiftsSettings = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings7.disallowed_stargifts = disallowedGiftsSettings;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = tLMethod_account_setGlobalPrivacySettings4.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 != null) {
                                                globalPrivacySettings7.flags |= 64;
                                                boolean z4 = disallowedGiftsSettings2.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity2.J0 = !z4;
                                                boolean z5 = disallowedGiftsSettings2.disallow_limited_stargifts;
                                                disallowedGiftsSettings.disallow_limited_stargifts = z5;
                                                privacyControlActivity2.L0 = !z5;
                                                boolean z6 = disallowedGiftsSettings2.disallow_unique_stargifts;
                                                disallowedGiftsSettings.disallow_unique_stargifts = z6;
                                                privacyControlActivity2.N0 = !z6;
                                                boolean z7 = disallowedGiftsSettings2.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity2.P0 = !z7;
                                                boolean z8 = disallowedGiftsSettings2.disallow_premium_gifts;
                                                disallowedGiftsSettings.disallow_premium_gifts = z8;
                                                privacyControlActivity2.R0 = !z8;
                                            }
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings7 = globalPrivacySettings4;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings4 = tLMethod_account_setGlobalPrivacySettings2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            cn.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    TLRPC.UserFull b22;
                                    byte b6 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings42 = tLMethod_account_setGlobalPrivacySettings4;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b6) {
                                        case 0:
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z2;
                                            globalPrivacySettings72.hide_read_marks = z2;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (globalPrivacySettings72.display_gifts_button != tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button && (b22 = privacyControlActivity22.getMessagesController().b2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                b22.display_gifts_button = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().p2(b22, false);
                                            }
                                            boolean z3 = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z3;
                                            globalPrivacySettings72.display_gifts_button = z3;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = globalPrivacySettings72.disallowed_stargifts;
                                            if (disallowedGiftsSettings == null) {
                                                disallowedGiftsSettings = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings72.disallowed_stargifts = disallowedGiftsSettings;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = tLMethod_account_setGlobalPrivacySettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 != null) {
                                                globalPrivacySettings72.flags |= 64;
                                                boolean z4 = disallowedGiftsSettings2.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity22.J0 = !z4;
                                                boolean z5 = disallowedGiftsSettings2.disallow_limited_stargifts;
                                                disallowedGiftsSettings.disallow_limited_stargifts = z5;
                                                privacyControlActivity22.L0 = !z5;
                                                boolean z6 = disallowedGiftsSettings2.disallow_unique_stargifts;
                                                disallowedGiftsSettings.disallow_unique_stargifts = z6;
                                                privacyControlActivity22.N0 = !z6;
                                                boolean z7 = disallowedGiftsSettings2.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity22.P0 = !z7;
                                                boolean z8 = disallowedGiftsSettings2.disallow_premium_gifts;
                                                disallowedGiftsSettings.disallow_premium_gifts = z8;
                                                privacyControlActivity22.R0 = !z8;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            });
        } else {
            atomicInteger = atomicInteger2;
        }
        if (i == 12 && (this.I0 != this.H0 || this.M0 != this.L0 || this.K0 != this.J0 || this.O0 != this.N0 || this.S0 != this.R0)) {
            atomicInteger.incrementAndGet();
            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings3 = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings3.settings = new TLRPC.TL_globalPrivacySettings();
            final TLRPC.GlobalPrivacySettings globalPrivacySettings6 = getContactsController().b0;
            TLRPC.GlobalPrivacySettings globalPrivacySettings7 = tLMethod_account_setGlobalPrivacySettings3.settings;
            globalPrivacySettings7.archive_and_mute_new_noncontact_peers = globalPrivacySettings6.archive_and_mute_new_noncontact_peers;
            globalPrivacySettings7.keep_archived_folders = globalPrivacySettings6.keep_archived_folders;
            globalPrivacySettings7.keep_archived_unmuted = globalPrivacySettings6.keep_archived_unmuted;
            globalPrivacySettings7.new_noncontact_peers_require_premium = globalPrivacySettings6.new_noncontact_peers_require_premium;
            globalPrivacySettings7.noncontact_peers_paid_stars = globalPrivacySettings6.noncontact_peers_paid_stars;
            globalPrivacySettings7.hide_read_marks = globalPrivacySettings6.hide_read_marks;
            globalPrivacySettings7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                TLRPC.GlobalPrivacySettings globalPrivacySettings8 = tLMethod_account_setGlobalPrivacySettings3.settings;
                globalPrivacySettings8.flags |= 64;
                globalPrivacySettings8.disallowed_stargifts = new TLRPC.DisallowedGiftsSettings();
                TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = tLMethod_account_setGlobalPrivacySettings3.settings.disallowed_stargifts;
                disallowedGiftsSettings.disallow_unlimited_stargifts = !this.K0;
                disallowedGiftsSettings.disallow_limited_stargifts = !this.M0;
                disallowedGiftsSettings.disallow_unique_stargifts = !this.O0;
                disallowedGiftsSettings.disallow_premium_gifts = !this.S0;
            }
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings3, new RequestDelegate(this) {
                public final PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (r5) {
                        case 0:
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings62 = globalPrivacySettings6;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings32 = tLMethod_account_setGlobalPrivacySettings3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            cn.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    TLRPC.UserFull b22;
                                    byte b6 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings42 = tLMethod_account_setGlobalPrivacySettings32;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b6) {
                                        case 0:
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z2;
                                            globalPrivacySettings72.hide_read_marks = z2;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (globalPrivacySettings72.display_gifts_button != tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button && (b22 = privacyControlActivity22.getMessagesController().b2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                b22.display_gifts_button = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().p2(b22, false);
                                            }
                                            boolean z3 = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z3;
                                            globalPrivacySettings72.display_gifts_button = z3;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = globalPrivacySettings72.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 == null) {
                                                disallowedGiftsSettings2 = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings72.disallowed_stargifts = disallowedGiftsSettings2;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings22 = tLMethod_account_setGlobalPrivacySettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings22 != null) {
                                                globalPrivacySettings72.flags |= 64;
                                                boolean z4 = disallowedGiftsSettings22.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings2.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity22.J0 = !z4;
                                                boolean z5 = disallowedGiftsSettings22.disallow_limited_stargifts;
                                                disallowedGiftsSettings2.disallow_limited_stargifts = z5;
                                                privacyControlActivity22.L0 = !z5;
                                                boolean z6 = disallowedGiftsSettings22.disallow_unique_stargifts;
                                                disallowedGiftsSettings2.disallow_unique_stargifts = z6;
                                                privacyControlActivity22.N0 = !z6;
                                                boolean z7 = disallowedGiftsSettings22.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings2.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity22.P0 = !z7;
                                                boolean z8 = disallowedGiftsSettings22.disallow_premium_gifts;
                                                disallowedGiftsSettings2.disallow_premium_gifts = z8;
                                                privacyControlActivity22.R0 = !z8;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings6;
                            final TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings4 = tLMethod_account_setGlobalPrivacySettings3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            cn.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    TLRPC.UserFull b22;
                                    byte b6 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings42 = tLMethod_account_setGlobalPrivacySettings4;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings722 = globalPrivacySettings72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b6) {
                                        case 0:
                                            boolean z2 = tLMethod_account_setGlobalPrivacySettings42.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z2;
                                            globalPrivacySettings722.hide_read_marks = z2;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (globalPrivacySettings722.display_gifts_button != tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button && (b22 = privacyControlActivity22.getMessagesController().b2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                b22.display_gifts_button = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().p2(b22, false);
                                            }
                                            boolean z3 = tLMethod_account_setGlobalPrivacySettings42.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z3;
                                            globalPrivacySettings722.display_gifts_button = z3;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = globalPrivacySettings722.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 == null) {
                                                disallowedGiftsSettings2 = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings722.disallowed_stargifts = disallowedGiftsSettings2;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings22 = tLMethod_account_setGlobalPrivacySettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings22 != null) {
                                                globalPrivacySettings722.flags |= 64;
                                                boolean z4 = disallowedGiftsSettings22.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings2.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity22.J0 = !z4;
                                                boolean z5 = disallowedGiftsSettings22.disallow_limited_stargifts;
                                                disallowedGiftsSettings2.disallow_limited_stargifts = z5;
                                                privacyControlActivity22.L0 = !z5;
                                                boolean z6 = disallowedGiftsSettings22.disallow_unique_stargifts;
                                                disallowedGiftsSettings2.disallow_unique_stargifts = z6;
                                                privacyControlActivity22.N0 = !z6;
                                                boolean z7 = disallowedGiftsSettings22.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings2.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity22.P0 = !z7;
                                                boolean z8 = disallowedGiftsSettings22.disallow_premium_gifts;
                                                disallowedGiftsSettings2.disallow_premium_gifts = z8;
                                                privacyControlActivity22.R0 = !z8;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            });
        }
        if (atomicInteger.get() > 0) {
            this.b.b(true);
        }
    }

    public final boolean G0() {
        if (!this.O0 && !this.K0 && !this.M0) {
            return true;
        }
        return false;
    }

    public final boolean H0(boolean z) {
        if (this.b.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xo6.M0(2131743172, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131746333, null);
                alertDialog$Builder.j(xo6.M0(2131754169, null), new j49(this, (byte) 0));
                alertDialog$Builder.g(xo6.M0(2131747142, null), new j49(this, (byte) 2));
                showDialog(efVar);
            }
            return false;
        }
        return true;
    }

    public final void I0() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        boolean z5;
        byte b;
        char c;
        boolean z6;
        boolean[] zArr;
        ArrayList arrayList;
        boolean[] zArr2;
        boolean[] zArr3;
        Boolean bool;
        ArrayList arrayList2 = this.r;
        byte b2 = 2;
        int i = this.H;
        if (i == 10) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = j03.r(this.currentAccount).b0;
            b2 = (globalPrivacySettings == null || !globalPrivacySettings.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 0;
            this.N = b2;
            this.h = b2;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (globalPrivacySettings != null && (globalPrivacySettings.flags & 32) != 0) {
                long k = Utilities.k(globalPrivacySettings.noncontact_peers_paid_stars, getMessagesController().r4.W1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            } else {
                this.Q = 10L;
                this.P = 10L;
            }
            ArrayList v = j03.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) v.get(i2);
                    if (privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                        TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule;
                        int size = tL_privacyValueAllowChatParticipants.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = ide.f(i3, 1, -tL_privacyValueAllowChatParticipants.chats.get(i3).longValue(), this.L);
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                        this.L.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule).users);
                    }
                }
            }
            arrayList2.clear();
            arrayList2.addAll(this.L);
            return;
        }
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean[] zArr4 = this.w;
        zArr4[0] = z;
        boolean[] zArr5 = this.I;
        zArr5[0] = z;
        zArr4[1] = false;
        zArr5[1] = false;
        boolean[] zArr6 = this.x;
        zArr6[0] = false;
        boolean[] zArr7 = this.J;
        zArr7[0] = false;
        if (i == 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        zArr6[1] = z2;
        zArr7[1] = z2;
        zArr6[2] = false;
        zArr7[2] = false;
        zArr6[3] = false;
        zArr7[3] = false;
        boolean[] zArr8 = this.y;
        zArr8[0] = false;
        boolean[] zArr9 = this.K;
        zArr9[0] = false;
        if (i == 12) {
            z3 = true;
        } else {
            z3 = false;
        }
        zArr8[1] = z3;
        zArr9[1] = z3;
        zArr8[2] = false;
        zArr9[2] = false;
        zArr8[3] = false;
        zArr9[3] = false;
        this.L = new ArrayList();
        this.M = new ArrayList();
        ArrayList v2 = j03.r(this.currentAccount).v(i);
        if (v2 != null && v2.size() != 0) {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z7 = false;
            boolean z8 = false;
            char c2 = 65535;
            while (i4 < v2.size()) {
                TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) v2.get(i4);
                if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                    TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants2 = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule2;
                    int size2 = tL_privacyValueAllowChatParticipants2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = ide.f(i5, 1, -tL_privacyValueAllowChatParticipants2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        tL_privacyValueAllowChatParticipants2 = tL_privacyValueAllowChatParticipants2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                        TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule2;
                        int i6 = 0;
                        for (int size3 = tL_privacyValueDisallowChatParticipants.chats.size(); i6 < size3; size3 = size3) {
                            i6 = ide.f(i6, 1, -tL_privacyValueDisallowChatParticipants.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowUsers) {
                            this.L.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule2).users);
                        } else if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowUsers) {
                            this.M.addAll(((TLRPC.TL_privacyValueDisallowUsers) privacyRule2).users);
                        } else if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowPremium) {
                            z7 = true;
                        } else {
                            if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowBots) {
                                bool = Boolean.TRUE;
                            } else if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowBots) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z9 = privacyRule2 instanceof TLRPC.TL_privacyValueAllowAll;
                                if (!z9) {
                                    boolean z10 = privacyRule2 instanceof TLRPC.TL_privacyValueDisallowAll;
                                    if (!z10 || z8) {
                                        if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowContacts) {
                                            c2 = 2;
                                            z8 = true;
                                        } else if (c2 == 65535) {
                                            if (!z9) {
                                                if (!z10 || z8) {
                                                    c2 = 2;
                                                }
                                            }
                                        }
                                    }
                                    c2 = 1;
                                }
                                c2 = 0;
                            }
                            bool2 = bool;
                        }
                        i4++;
                        zArr5 = zArr3;
                        zArr6 = zArr;
                        v2 = arrayList;
                        zArr4 = zArr2;
                    }
                }
                zArr3 = zArr5;
                i4++;
                zArr5 = zArr3;
                zArr6 = zArr;
                v2 = arrayList;
                zArr4 = zArr2;
            }
            boolean[] zArr10 = zArr6;
            boolean[] zArr11 = zArr4;
            boolean[] zArr12 = zArr5;
            if (c2 != 0 && (c2 != 65535 || (this.M.size() <= 0 && (bool2 == null || bool2.booleanValue())))) {
                b = 2;
                if (c2 != 2) {
                    if (c2 == 65535 && this.M.size() > 0 && this.L.size() > 0) {
                        b = 2;
                    } else {
                        byte b3 = 1;
                        if (c2 != 1) {
                            if (c2 == 65535 && (this.L.size() > 0 || (bool2 != null && bool2.booleanValue()))) {
                                b3 = 1;
                            }
                            b = 2;
                        }
                        this.N = b3;
                        b = 2;
                    }
                }
                this.N = b;
            } else {
                b = 2;
                this.N = (byte) 0;
            }
            byte b4 = this.N;
            if (b4 == b) {
                c = 0;
            } else {
                c = 1;
            }
            zArr11[c] = z7;
            zArr12[c] = z7;
            if (bool2 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            zArr10[b4] = z6;
            zArr7[b4] = z6;
            zArr8[b4] = false;
            zArr9[b4] = false;
            y4b y4bVar = this.b;
            if (y4bVar != null) {
                y4bVar.a(false, false);
            }
        } else {
            this.N = (byte) 1;
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.N;
        arrayList2.addAll(this.L);
        arrayList3.addAll(this.M);
        if (i == 6) {
            ArrayList v3 = j03.r(this.currentAccount).v(7);
            if (v3 != null && v3.size() != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    TLRPC.PrivacyRule privacyRule3 = (TLRPC.PrivacyRule) v3.get(i7);
                    if (privacyRule3 instanceof TLRPC.TL_privacyValueAllowAll) {
                        this.O = (byte) 0;
                        break;
                    } else if (privacyRule3 instanceof TLRPC.TL_privacyValueDisallowAll) {
                        this.O = (byte) 2;
                        break;
                    } else if (privacyRule3 instanceof TLRPC.TL_privacyValueAllowContacts) {
                        this.O = (byte) 1;
                        break;
                    } else {
                        i7++;
                    }
                }
            } else {
                this.O = (byte) 0;
            }
            this.n = this.O;
        }
        if (i == 0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().b0;
            if (globalPrivacySettings2 != null && globalPrivacySettings2.hide_read_marks) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.F0 = z5;
            this.G0 = z5;
        }
        if (i == 12) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = getContactsController().b0;
            if (globalPrivacySettings3 != null && globalPrivacySettings3.display_gifts_button) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.H0 = z4;
            this.I0 = z4;
            if (globalPrivacySettings3 != null && (disallowedGiftsSettings = globalPrivacySettings3.disallowed_stargifts) != null) {
                boolean z11 = !disallowedGiftsSettings.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !disallowedGiftsSettings.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !disallowedGiftsSettings.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !disallowedGiftsSettings.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !disallowedGiftsSettings.disallow_premium_gifts;
                this.S0 = z15;
                this.R0 = z15;
            } else {
                this.K0 = true;
                this.J0 = true;
                this.M0 = true;
                this.L0 = true;
                this.O0 = true;
                this.N0 = true;
                this.Q0 = true;
                this.P0 = true;
                this.S0 = true;
                this.R0 = true;
            }
        }
        Y0(false);
        cn.Z3(this.c);
    }

    public final void J0() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings;
        TLRPC.PrivacyRule privacyRule;
        int i;
        int i2;
        this.b.b(false);
        int i3 = this.H;
        if ((i3 == 10 || i3 == 1 || i3 == 2) && this.N != 0 && (globalPrivacySettings = j03.r(this.currentAccount).b0) != null && (globalPrivacySettings.new_noncontact_peers_require_premium || globalPrivacySettings.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i4 = 0; i4 < 2; i4++) {
                int i5 = iArr[i4];
                ArrayList v = j03.r(this.currentAccount).v(i5);
                if (i5 != i3) {
                    if (v != null) {
                        int size = v.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = v.get(i6);
                            i6++;
                            TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) obj;
                            if (TLRPC.TL_privacyValueAllowAll.class.isInstance(privacyRule2)) {
                                privacyRule = (TLRPC.PrivacyRule) TLRPC.TL_privacyValueAllowAll.class.cast(privacyRule2);
                                break;
                            }
                        }
                    }
                    privacyRule = null;
                    if (privacyRule != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        if (i5 == 1) {
                            i = 2131752070;
                        } else {
                            i = 2131752072;
                        }
                        String M0 = xo6.M0(i, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        if (i5 == 1) {
                            i2 = 2131752071;
                        } else {
                            i2 = 2131752073;
                        }
                        efVar.X = xo6.M0(i2, null);
                        alertDialog$Builder.j(xo6.M0(2131752069, null), new ri(this, i5, (byte) 19));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), new j49(this, (byte) 1));
                        alertDialog$Builder.o();
                        return;
                    }
                }
            }
        }
        finishFragment();
    }

    public final boolean K0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PrivacyControlActivity.K0():boolean");
    }

    public final void L0(TLRPC.TL_error tL_error, TLObject tLObject, boolean[] zArr) {
        if (tL_error == null) {
            TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject;
            pq7.v1(this.currentAccount).o4(privacyrules.users, false);
            pq7.v1(this.currentAccount).h4(privacyrules.chats, false);
            j03.r(this.currentAccount).M(13, privacyrules.rules);
            cn.g3(new l49(this, zArr, (byte) 0));
            return;
        }
        T0();
    }

    public final void M0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error == null) {
            j03.r(this.currentAccount).M(7, ((TL_account.privacyRules) tLObject).rules);
            if (atomicInteger.decrementAndGet() == 0) {
                J0();
                return;
            }
            return;
        }
        d61.b0(this).g0(tL_error, false);
    }

    public final void N0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error == null) {
            TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject;
            pq7.v1(this.currentAccount).o4(privacyrules.users, false);
            pq7.v1(this.currentAccount).h4(privacyrules.chats, false);
            j03.r(this.currentAccount).M(this.H, privacyrules.rules);
            if (atomicInteger.decrementAndGet() == 0) {
                J0();
                return;
            }
            return;
        }
        T0();
    }

    public final void O0() {
        TLRPC.Photo photo;
        this.C0 = null;
        this.D0 = null;
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().n);
        if (b2 != null && (photo = b2.fallback_photo) != null) {
            b2.flags &= -4194305;
            b2.fallback_photo = null;
            getMessagesStorage().p2(b2, true);
            V0();
            Y0(true);
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            tL_inputPhoto.file_reference = bArr;
            if (bArr == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            pq7.v1(this.currentAccount).j0(tL_inputPhoto);
            j38.f(this.currentAccount).k(j38.e0, new Object[0]);
        }
    }

    public final void P0(int i, View view) {
        ArrayList arrayList;
        String str;
        int i2;
        boolean z;
        boolean z2;
        char c;
        byte b;
        tz0 tz0Var = tz0.APP_ERROR;
        if (i == this.currentPhotoForRestRow) {
            ef efVar = el.L(getParentActivity(), xo6.M0(2131745850, null), xo6.M0(2131745851, null), xo6.M0(2131745882, null), new i49(this, (byte) 1), null).a;
            efVar.show();
            efVar.i();
            return;
        }
        byte b2 = 2;
        byte b3 = 0;
        r9 = false;
        boolean z3 = false;
        if (i == this.photoForRestRow) {
            m06 m06Var = this.x0;
            if (m06Var != null) {
                m06Var.n(false, new wd((byte) 10), new fr8(this, (byte) 2), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
            }
        } else if (this.H == 10 && i == this.T && !getMessagesController().r4.C2.f && !getUserConfig().p()) {
            d61.b0(this).L(2131624228, xo6.M0(2131747333, null), cn.W2(xo6.M0(2131747334, null)), xo6.M0(2131747335, null), new i49(this, (byte) 2)).j();
            tz0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            cn.E3(i3, view, null);
        } else if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            d61.b0(this).L(2131624228, xo6.M0(2131747333, null), cn.W2(xo6.M0(2131747334, null)), xo6.M0(2131747335, null), new i49(this, (byte) 3)).j();
            tz0Var.a();
            int i4 = -this.T0;
            this.T0 = i4;
            cn.E3(i4, view, null);
        } else if (i != this.nobodyRow && i != this.everybodyRow && i != this.T && i != this.l0) {
            if (i != this.c0 && i != this.b0) {
                if (i != this.Y && i != this.X) {
                    if (i == this.g0) {
                        presentFragment(new PrivacyControlActivity(3, false));
                        return;
                    } else if (i == this.readRow) {
                        this.G0 = !this.G0;
                        W0();
                        ((g5c) view).setChecked(this.G0);
                        return;
                    } else if (i == this.j0) {
                        presentFragment(new PremiumPreviewFragment(0, "lastseen"));
                        return;
                    } else if (i == this.showGiftIconRow) {
                        this.I0 = !this.I0;
                        W0();
                        ((g5c) view).setChecked(this.I0);
                        return;
                    } else if (i == this.r0) {
                        if (this.M0 && !getUserConfig().p()) {
                            int i5 = -this.T0;
                            this.T0 = i5;
                            cn.E3(i5, view, null);
                            U0();
                            return;
                        }
                        boolean G0 = G0();
                        this.M0 = !this.M0;
                        W0();
                        g5c g5cVar = (g5c) view;
                        g5cVar.setChecked(this.M0);
                        if (this.M0 && !getUserConfig().p()) {
                            g5cVar.setCheckBoxIcon(2131232544);
                        }
                        if (G0 != G0()) {
                            Y0(true);
                            cn.Z3(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.q0) {
                        if (this.K0 && !getUserConfig().p()) {
                            int i6 = -this.T0;
                            this.T0 = i6;
                            cn.E3(i6, view, null);
                            U0();
                            return;
                        }
                        boolean G02 = G0();
                        this.K0 = !this.K0;
                        W0();
                        g5c g5cVar2 = (g5c) view;
                        g5cVar2.setChecked(this.K0);
                        if (this.K0 && !getUserConfig().p()) {
                            g5cVar2.setCheckBoxIcon(2131232544);
                        }
                        if (G02 != G0()) {
                            Y0(true);
                            cn.Z3(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.s0) {
                        if (this.O0 && !getUserConfig().p()) {
                            int i7 = -this.T0;
                            this.T0 = i7;
                            cn.E3(i7, view, null);
                            U0();
                            return;
                        }
                        boolean G03 = G0();
                        this.O0 = !this.O0;
                        W0();
                        g5c g5cVar3 = (g5c) view;
                        g5cVar3.setChecked(this.O0);
                        if (this.O0 && !getUserConfig().p()) {
                            g5cVar3.setCheckBoxIcon(2131232544);
                        }
                        if (G03 != G0()) {
                            Y0(true);
                            cn.Z3(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.t0) {
                        if (this.Q0 && !getUserConfig().p()) {
                            int i8 = -this.T0;
                            this.T0 = i8;
                            cn.E3(i8, view, null);
                            U0();
                            return;
                        }
                        boolean G04 = G0();
                        this.Q0 = !this.Q0;
                        W0();
                        g5c g5cVar4 = (g5c) view;
                        g5cVar4.setChecked(this.Q0);
                        if (this.Q0 && !getUserConfig().p()) {
                            g5cVar4.setCheckBoxIcon(2131232544);
                        }
                        if (G04 != G0()) {
                            Y0(true);
                            cn.Z3(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.u0) {
                        if (this.S0 && !getUserConfig().p()) {
                            int i9 = -this.T0;
                            this.T0 = i9;
                            cn.E3(i9, view, null);
                            U0();
                            return;
                        }
                        boolean G05 = G0();
                        this.S0 = !this.S0;
                        W0();
                        g5c g5cVar5 = (g5c) view;
                        g5cVar5.setChecked(this.S0);
                        if (this.S0 && !getUserConfig().p()) {
                            g5cVar5.setCheckBoxIcon(2131232544);
                        }
                        if (G05 != G0()) {
                            Y0(true);
                            cn.Z3(this.c);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (this.H == 12 && G0()) {
                    int i10 = -this.T0;
                    this.T0 = i10;
                    cn.E3(i10, view, null);
                    return;
                } else {
                    if (i == this.Y) {
                        arrayList = this.M;
                    } else {
                        arrayList = this.L;
                    }
                    Bundle bundle = new Bundle();
                    if (i == this.Y) {
                        str = "isNeverShare";
                    } else {
                        str = "isAlwaysShare";
                    }
                    bundle.putBoolean(str, true);
                    if (this.H != 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    bundle.putInt("chatAddType", i2);
                    if (i == this.X && this.H == 1) {
                        bundle.putBoolean("allowPremium", true);
                    }
                    if (this.H == 12 && ((b = this.N) != 1 ? !(b != 2 ? b != 0 || i != this.Y : i != this.X) : i == this.X)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bundle.putBoolean("allowMiniapps", z);
                    ep5 ep5Var = new ep5(bundle);
                    if (this.H == 10) {
                        ep5Var.P = xo6.M0(2131745852, null);
                    }
                    if (i == this.X) {
                        boolean[] zArr = this.I;
                        if (this.N == 2) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (zArr[c]) {
                            z2 = true;
                            if (z && this.J[this.N]) {
                                z3 = true;
                            }
                            ep5Var.B0(arrayList, z2, z3);
                            ep5Var.x = new pu3(i, this, z);
                            ep5Var.i0 = true;
                            presentFragment(ep5Var);
                            return;
                        }
                    }
                    z2 = false;
                    if (z) {
                        z3 = true;
                    }
                    ep5Var.B0(arrayList, z2, z3);
                    ep5Var.x = new pu3(i, this, z);
                    ep5Var.i0 = true;
                    presentFragment(ep5Var);
                    return;
                }
            }
            if (i != this.b0) {
                b3 = 1;
            }
            if (b3 != this.O) {
                this.O = b3;
                W0();
                Y0(true);
            }
        } else if (this.H == 12 && G0()) {
            int i11 = -this.T0;
            this.T0 = i11;
            cn.E3(i11, view, null);
        } else {
            if (i == this.nobodyRow) {
                b2 = 1;
            } else if (i == this.everybodyRow) {
                b2 = 0;
            } else if (i == this.l0) {
                b2 = 3;
            }
            if (b2 == this.N) {
                return;
            }
            this.N = b2;
            w51.e();
            W0();
            Y0(true);
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().n);
            b2.flags |= 4194304;
            b2.fallback_photo = tL_photos_photo.photo;
            getMessagesStorage().p2(b2, true);
            j38.f(this.currentAccount).k(j38.e0, new Object[0]);
            TLRPC.PhotoSize y = ok4.y(tL_photos_photo.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(tL_photos_photo.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                ok4.I(this.currentAccount);
                File M = ok4.M(y, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String i = xyb.i(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                wz5.z().P(i, xyb.i(sb2, y.location.local_id, "@50_50"), xz5.e(y.location));
            }
            if (y2 != null && this.C0 != null) {
                ok4.I(this.currentAccount);
                File M2 = ok4.M(y2, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.C0.location, null, true, true).renameTo(M2);
            }
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new z19((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ef efVar = alertDialog$Builder.a;
                if (i == 1) {
                    efVar.X = xo6.M0(2131742224, null);
                } else {
                    efVar.X = xo6.M0(2131751608, null);
                }
                efVar.V = xo6.M0(2131689472, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), new ol8(this, f1, (byte) 14));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
                return;
            }
        }
        F0();
    }

    public final void S0() {
        s49 s49Var;
        s49 s49Var2 = this.d;
        if (s49Var2 != null) {
            s49Var2.e.k.fwd_from.from_id = new TLRPC.TL_peerUser();
            byte b = this.N;
            if (b == 0) {
                String M0 = xo6.M0(2131746398, null);
                ws5 ws5Var = this.e;
                if (ws5Var != null) {
                    ws5Var.v(M0);
                }
                s49Var = this.d;
                s49Var.e.k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = xo6.M0(2131746394, null);
                ws5 ws5Var2 = this.e;
                if (ws5Var2 != null) {
                    ws5Var2.v(M02);
                }
                s49Var = this.d;
                s49Var.e.k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = xo6.M0(2131746399, null);
                ws5 ws5Var3 = this.e;
                if (ws5Var3 != null) {
                    ws5Var3.v(M03);
                }
                s49Var = this.d;
                s49Var.e.k.fwd_from.from_id.user_id = 1L;
            }
            s49Var.b.M1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131746401, null);
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        showDialog(efVar);
    }

    public final void U0() {
        d61.b0(this).L(2131624228, xo6.M0(2131747333, null), cn.W2(xo6.M0(2131747334, null)), xo6.M0(2131747335, null), new i49(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        c5c c5cVar = this.z0;
        if (c5cVar != null) {
            if (this.C0 == null) {
                c5cVar.getTextView().k(xo6.a0("SetPhotoForRest", null, 2131745070, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                c5cVar.getTextView().k(xo6.a0("UpdatePhotoForRest", null, 2131743263, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        yg0 yg0Var = this.A0;
        if (yg0Var != null && (photoSize = this.C0) != null) {
            TLRPC.Photo photo = this.D0;
            if (photo != null) {
                yg0Var.m(xz5.i(photoSize, photo), "50_50", null, hwc.h(this.currentAccount).f());
            } else {
                yg0Var.m(xz5.e(photoSize.location), "50_50", null, hwc.h(this.currentAccount).f());
            }
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        s49 s49Var;
        if (this.e != null && (s49Var = this.d) != null && this.fragmentView != null) {
            if (s49Var.getParent() == this.c && this.d.isAttachedToWindow()) {
                s49 s49Var2 = this.d;
                int[] iArr = this.f;
                s49Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                this.fragmentView.getLocationInWindow(iArr);
                this.e.z(this.d.b.getForwardNameCenterX() + this.d.b.getLeft() + (i - iArr[0]), cn.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
                return;
            }
            this.e.f(false);
        }
    }

    public final void Y0(boolean z) {
        o49 o49Var;
        int i;
        ArrayList arrayList;
        byte b;
        vp9 W;
        byte b2;
        boolean z2;
        byte b3;
        boolean z3;
        TLRPC.UserFull b22;
        if (z) {
            o49Var = new o49(this);
            o49Var.e(o49Var.b);
            o49Var.a = this.w0;
        } else {
            o49Var = null;
        }
        this.photoForRestRow = -1;
        this.currentPhotoForRestRow = -1;
        this.e0 = -1;
        this.R = -1;
        this.setBirthdayRow = -1;
        this.d0 = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.X = -1;
        this.Y = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.U = -1;
        this.V = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.readRow = -1;
        this.nobodyRow = -1;
        this.W = -1;
        this.Z = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.priceRow = -1;
        this.o0 = -1;
        this.n0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.showGiftIconRow = -1;
        this.p0 = -1;
        this.giftTypesHeaderRow = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = 0;
        int i2 = this.H;
        if (i2 == 12) {
            this.showGiftIconRow = 0;
            this.w0 = 2;
            this.p0 = 1;
        }
        if (i2 == 11 && (b22 = getMessagesController().b2(getUserConfig().e())) != null && b22.birthday == null) {
            int i3 = this.w0;
            this.w0 = i3 + 1;
            this.setBirthdayRow = i3;
        }
        int i4 = this.H;
        if (i4 == 5) {
            int i5 = this.w0;
            this.w0 = i5 + 1;
            this.R = i5;
        }
        int i6 = this.w0;
        this.S = i6;
        this.everybodyRow = i6 + 1;
        int i7 = i6 + 3;
        this.w0 = i7;
        this.T = i6 + 2;
        if (i4 == 4 || i4 == 9 || i4 == 14 || i4 == 0 || i4 == 2 || i4 == 3 || i4 == 5 || i4 == 6 || i4 == 8 || i4 == 1 || i4 == 11 || i4 == 12) {
            this.w0 = i6 + 4;
            this.nobodyRow = i7;
        }
        if (getMessagesController().r4.Z1.f && this.H == 10) {
            int i8 = this.w0;
            this.w0 = i8 + 1;
            this.l0 = i8;
        }
        int i9 = this.H;
        if (i9 == 6 && this.N == 1) {
            int i10 = this.w0;
            this.d0 = i10;
            this.a0 = i10 + 1;
            this.b0 = i10 + 2;
            this.w0 = i10 + 4;
            this.c0 = i10 + 3;
        }
        if (i9 == 10 && this.N == 3) {
            int i11 = this.w0;
            i = i11 + 1;
            this.w0 = i;
            this.V = i11;
        } else {
            int i12 = this.w0;
            i = i12 + 1;
            this.w0 = i;
            this.U = i12;
        }
        if (i9 == 10) {
            if (this.N == 3) {
                this.m0 = i;
                this.w0 = i + 2;
                this.priceRow = i + 1;
                if (!getUserConfig().p()) {
                    int i13 = this.w0;
                    this.w0 = i13 + 1;
                    this.n0 = i13;
                }
                int i14 = this.w0;
                this.w0 = i14 + 1;
                this.o0 = i14;
                if (getUserConfig().p()) {
                    int i15 = this.w0;
                    this.W = i15;
                    this.X = i15 + 1;
                    this.w0 = i15 + 3;
                    this.Z = i15 + 2;
                }
            }
        } else if (i9 != 8 || getUserConfig().p()) {
            int i16 = this.w0;
            int i17 = i16 + 1;
            this.w0 = i17;
            this.W = i16;
            byte b4 = this.N;
            if (b4 == 1 || b4 == 2) {
                int i18 = i16 + 2;
                this.w0 = i18;
                this.X = i17;
                i17 = i18;
            }
            if (b4 == 0 || b4 == 2) {
                int i19 = i17 + 1;
                this.w0 = i19;
                this.Y = i17;
                i17 = i19;
            }
            int i20 = i17 + 1;
            this.w0 = i20;
            this.Z = i17;
            int i21 = this.H;
            if (i21 == 2) {
                this.f0 = i20;
                this.g0 = i17 + 2;
                this.w0 = i17 + 4;
                this.h0 = i17 + 3;
            }
            if (i21 == 4 && (this.M.size() > 0 || (b = this.N) == 2 || b == 1)) {
                int i22 = this.w0;
                int i23 = i22 + 1;
                this.w0 = i23;
                this.photoForRestRow = i22;
                if (this.C0 != null) {
                    int i24 = i22 + 2;
                    this.w0 = i24;
                    this.currentPhotoForRestRow = i23;
                    i23 = i24;
                }
                this.w0 = i23 + 1;
                this.e0 = i23;
            }
            if (this.H == 0 && (this.N != 0 || ((arrayList = this.M) != null && !arrayList.isEmpty()))) {
                int i25 = this.w0;
                this.readRow = i25;
                this.w0 = i25 + 2;
                this.i0 = i25 + 1;
            }
            if (this.H == 0 && !getMessagesController().R3()) {
                int i26 = this.w0;
                this.j0 = i26;
                this.w0 = i26 + 2;
                this.k0 = i26 + 1;
            }
        }
        if (this.H == 12) {
            int i27 = this.w0;
            this.giftTypesHeaderRow = i27;
            this.r0 = i27 + 1;
            this.q0 = i27 + 2;
            this.s0 = i27 + 3;
            this.t0 = i27 + 4;
            this.u0 = i27 + 5;
            this.w0 = i27 + 7;
            this.v0 = i27 + 6;
        }
        S0();
        r49 r49Var = this.a;
        if (r49Var != null) {
            if (z) {
                int childCount = this.c.getChildCount();
                for (int i28 = 0; i28 < childCount; i28++) {
                    View childAt = this.c.getChildAt(i28);
                    if (childAt instanceof ck9) {
                        uo9 uo9Var = this.c;
                        View I = uo9Var.I(childAt);
                        if (I == null) {
                            W = null;
                        } else {
                            W = uo9Var.W(I);
                        }
                        if (W != null) {
                            int b5 = W.b();
                            ck9 ck9Var = (ck9) childAt;
                            int i29 = this.everybodyRow;
                            if (b5 != i29 && b5 != this.T && b5 != this.nobodyRow && b5 != this.l0) {
                                if (b5 == this.c0) {
                                    b3 = 1;
                                } else {
                                    b3 = 0;
                                }
                                if (this.O == b3) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                ck9Var.a(z3, true);
                            } else {
                                if (b5 == i29) {
                                    b2 = 0;
                                } else if (b5 == this.T) {
                                    b2 = 2;
                                } else if (b5 == this.nobodyRow) {
                                    b2 = 1;
                                } else {
                                    b2 = 3;
                                }
                                if (this.N == b2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ck9Var.a(z2, true);
                            }
                        }
                    }
                }
                o49Var.e(o49Var.c);
                v28.a(o49Var, true).c(this.a);
                cn.Z3(this.c);
                return;
            }
            r49Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.dd));
        hashSet.add(Integer.valueOf(l8c.xb));
        hashSet.add(Integer.valueOf(l8c.wb));
        hashSet.add(Integer.valueOf(l8c.vb));
        hashSet.add(Integer.valueOf(l8c.ub));
        hashSet.add(Integer.valueOf(l8c.nb));
        hashSet.add(Integer.valueOf(l8c.mb));
        hashSet.add(Integer.valueOf(l8c.qb));
        hashSet.add(Integer.valueOf(l8c.pb));
        hashSet.add(Integer.valueOf(l8c.ob));
        hashSet.add(Integer.valueOf(l8c.lb));
        hashSet.add(Integer.valueOf(l8c.na));
        hashSet.add(Integer.valueOf(l8c.Oc));
        hashSet.add(Integer.valueOf(l8c.la));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile3 != null || inputFile4 != null) {
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                        tLMethod_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    TLRPC.VideoSize videoSize2 = videoSize;
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tLMethod_photos_uploadProfilePhoto.fallback = true;
                    tLMethod_photos_uploadProfilePhoto.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new uk5(privacyControlActivity, (byte) 19));
                    TLRPC.TL_user tL_user = new TLRPC.TL_user();
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    tL_user.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_small = photoSize3.location;
                    tL_userProfilePhoto.photo_big = photoSize.location;
                    tL_user.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    tL_user.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    tL_user.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    d61.b0(privacyControlActivity).V(Collections.singletonList(tL_user), xo6.M0(2131746827, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    @Override
    public final boolean canBeginSlide() {
        return H0(true);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        int i = this.H;
        if (i == 5) {
            this.d = new s49(this, context);
        }
        this.simpleActionBar.setBackButtonImage(2131231249);
        if (i == 6) {
            this.simpleActionBar.setTitle(xo6.M0(2131746353, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(xo6.M0(2131746400, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(xo6.M0(2131746340, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(xo6.M0(2131746430, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(xo6.M0(2131746367, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(xo6.M0(2131746363, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(xo6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(xo6.M0(2131746380, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(xo6.M0(2131746321, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(xo6.M0(2131746378, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(xo6.M0(2131746373, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(xo6.M0(2131746423, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(xo6.M0(2131746392, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 29));
        this.simpleActionBar.E();
        y4b D = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new r49(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.c = uo9Var;
        uo9Var.z1();
        this.c.setLayoutManager(new di6(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((th3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, mgf.c(-1.0f, -1));
        if (this.d != null) {
            ws5 ws5Var = new ws5(context, 1);
            ws5Var.r(true);
            ws5Var.h = cn.M(250.0f);
            ws5Var.d = -1L;
            ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            ws5Var.a0 = false;
            this.e = ws5Var;
            ws5Var.setPadding(cn.M(19.0f), 0, cn.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, mgf.e(-1, 150, 55));
            this.c.l(new lk7(this, (byte) 9));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new ep4(this, (byte) 26));
        n49 n49Var = new n49(this);
        n49Var.n(350L);
        n49Var.o(m93.h);
        n49Var.C = false;
        this.c.setItemAnimator(n49Var);
        S0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s49 s49Var;
        if (i == j38.m0) {
            I0();
        } else if (i == j38.r4) {
            this.c.n1();
        } else if (i == j38.I4 && (s49Var = this.d) != null) {
            s49Var.invalidate();
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Pc));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qc));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Fd));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Lb));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hd));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nb));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Jd));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ob));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ld));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qb));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yd));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.dc));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Zd));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yb));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return H0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        I0();
        Y0(false);
        j38.f(this.currentAccount).b(this, j38.m0);
        j38.e().b(this, j38.I4);
        j38.e().b(this, j38.r4);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.m0);
        j38.e().n(this, j38.I4);
        j38.e().n(this, j38.r4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        m06 m06Var = this.x0;
        if (m06Var != null) {
            m06Var.i();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        Y0(false);
        m06 m06Var = this.x0;
        if (m06Var != null) {
            m06Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            s49 s49Var = this.d;
            if (s49Var != null) {
                s49Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}
