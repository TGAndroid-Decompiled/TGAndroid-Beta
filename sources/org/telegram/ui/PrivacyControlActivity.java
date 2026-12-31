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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacyControlActivity;
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements ss7, gr5 {
    public wf0 A0;
    public lu2 B0;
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
    public ts8 a;
    public int a0;
    public soa b;
    public int b0;
    public rb9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public b58 d;
    public int d0;
    public wj5 e;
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
    public final hr5 x0;
    public final boolean[] y;
    public a79 y0;
    public rre z0;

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
            uv2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            hr5 hr5Var = new hr5(0, true, true);
            this.x0 = hr5Var;
            hr5Var.a = this;
            hr5Var.b = this;
            t8d c2 = getMessagesController().c2(getUserConfig().n);
            if (iif.s(c2) && (y = le4.y(c2.fallback_photo.sizes, 1000, false, null, false)) != null) {
                this.C0 = y;
                this.D0 = c2.fallback_photo;
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void D(final k1c k1cVar, final k1c k1cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final dbd dbdVar) {
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                k1c k1cVar3 = k1cVar;
                k1c k1cVar4 = k1cVar2;
                if (k1cVar3 != null || k1cVar4 != null) {
                    ?? tLMethod = new TLMethod();
                    if (k1cVar3 != null) {
                        tLMethod.file = k1cVar3;
                        tLMethod.flags |= 1;
                    }
                    if (k1cVar4 != null) {
                        tLMethod.video = k1cVar4;
                        int i = tLMethod.flags;
                        tLMethod.video_start_ts = d;
                        tLMethod.flags = i | 6;
                    }
                    dbd dbdVar2 = dbdVar;
                    if (dbdVar2 != null) {
                        tLMethod.video_emoji_markup = dbdVar2;
                        tLMethod.flags |= 16;
                    }
                    tLMethod.fallback = true;
                    tLMethod.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(tLMethod, new zg5(privacyControlActivity, (byte) 18));
                    s8d s8dVar = new s8d();
                    ?? tLObject = new TLObject();
                    s8dVar.photo = tLObject;
                    tLObject.photo_small = photoSize3.location;
                    tLObject.photo_big = photoSize.location;
                    s8dVar.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    s8dVar.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    s8dVar.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    j41.b0(privacyControlActivity).V(Collections.singletonList(s8dVar), rf6.M0(2131746797, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    public final void E0() {
        final AtomicInteger atomicInteger;
        char c;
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
                    nyd nydVar = new nyd();
                    nydVar.key = y4c.inputPrivacyKeyNoPaidMessages;
                    nydVar.rules.add(new TLObject());
                    if (this.N != 0 && this.L.size() > 0) {
                        f5c f5cVar = new f5c();
                        c5c c5cVar = new c5c();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (nth.D(longValue)) {
                                s8d b2 = gg7.w1(this.currentAccount).b2(l);
                                if (b2 != null) {
                                    f5cVar.users.add(gg7.w1(this.currentAccount).u1(b2));
                                }
                            } else {
                                c5cVar.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        nydVar.rules.add(f5cVar);
                        nydVar.rules.add(c5cVar);
                    }
                    getConnectionsManager().sendRequest(nydVar, new pa7(this, zArr, (byte) 13));
                }
            }
            ?? tLMethod = new TLMethod();
            tLMethod.settings = new TLObject();
            qyb qybVar = getContactsController().b0;
            if (qybVar != null) {
                qyb qybVar2 = tLMethod.settings;
                qybVar2.flags = qybVar.flags;
                qybVar2.disallowed_stargifts = qybVar.disallowed_stargifts;
                qybVar2.archive_and_mute_new_noncontact_peers = qybVar.archive_and_mute_new_noncontact_peers;
                qybVar2.noncontact_peers_paid_stars = qybVar.noncontact_peers_paid_stars;
                qybVar2.keep_archived_folders = qybVar.keep_archived_folders;
                qybVar2.keep_archived_unmuted = qybVar.keep_archived_unmuted;
                qybVar2.hide_read_marks = qybVar.hide_read_marks;
            }
            byte b = this.N;
            qyb qybVar3 = tLMethod.settings;
            if (b == 3) {
                qybVar3.flags |= 32;
                qybVar3.noncontact_peers_paid_stars = this.Q;
                qybVar3.new_noncontact_peers_require_premium = false;
            } else {
                qybVar3.flags |= 32;
                qybVar3.noncontact_peers_paid_stars = 0L;
                if (b == 2) {
                    z = true;
                }
                qybVar3.new_noncontact_peers_require_premium = z;
            }
            getConnectionsManager().sendRequest(tLMethod, new gv0(this, zArr, qybVar, (Object) tLMethod, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        nyd nydVar2 = new nyd();
        if (i == 6) {
            nydVar2.key = y4c.inputPrivacyKeyPhoneNumber;
            if (this.N == 1) {
                nyd nydVar3 = new nyd();
                nydVar3.key = y4c.inputPrivacyKeyAddedByPhone;
                byte b3 = this.O;
                ArrayList<z4c> arrayList2 = nydVar3.rules;
                if (b3 == 0) {
                    arrayList2.add(new TLObject());
                } else {
                    arrayList2.add(new TLObject());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(nydVar3, new RequestDelegate(this) {
                    public final PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (r3) {
                            case 0:
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger2;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b4 = r5;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b4) {
                                            case 0:
                                                privacyControlActivity2.M0(jxbVar2, tLObject2, atomicInteger4);
                                                return;
                                            default:
                                                privacyControlActivity2.N0(jxbVar2, tLObject2, atomicInteger4);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger4 = atomicInteger2;
                                pm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b4 = r5;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b4) {
                                            case 0:
                                                privacyControlActivity22.M0(jxbVar2, tLObject2, atomicInteger42);
                                                return;
                                            default:
                                                privacyControlActivity22.N0(jxbVar2, tLObject2, atomicInteger42);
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
            nydVar2.key = y4c.inputPrivacyKeyForwards;
        } else if (i == 4) {
            nydVar2.key = y4c.inputPrivacyKeyProfilePhoto;
        } else if (i == 9) {
            nydVar2.key = y4c.inputPrivacyKeyAbout;
        } else if (i == 14) {
            nydVar2.key = y4c.inputPrivacyKeySavedMusic;
        } else if (i == 3) {
            nydVar2.key = y4c.inputPrivacyKeyPhoneP2P;
        } else if (i == 2) {
            nydVar2.key = y4c.inputPrivacyKeyPhoneCall;
        } else if (i == 1) {
            nydVar2.key = y4c.inputPrivacyKeyChatInvite;
        } else if (i == 8) {
            nydVar2.key = y4c.inputPrivacyKeyVoiceMessages;
        } else if (i == 11) {
            nydVar2.key = y4c.inputPrivacyKeyBirthday;
        } else if (i == 12) {
            nydVar2.key = y4c.inputPrivacyKeyStarGiftsAutoSave;
        } else {
            nydVar2.key = y4c.inputPrivacyKeyStatusTimestamp;
        }
        if (this.N != 0 && this.L.size() > 0) {
            f5c f5cVar2 = new f5c();
            c5c c5cVar2 = new c5c();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (nth.D(longValue2)) {
                    s8d b22 = gg7.w1(this.currentAccount).b2(l2);
                    if (b22 != null) {
                        f5cVar2.users.add(gg7.w1(this.currentAccount).u1(b22));
                    }
                } else {
                    c5cVar2.chats.add(Long.valueOf(-longValue2));
                }
            }
            nydVar2.rules.add(f5cVar2);
            nydVar2.rules.add(c5cVar2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            h5c h5cVar = new h5c();
            g5c g5cVar = new g5c();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (nth.D(longValue3)) {
                    s8d b23 = getMessagesController().b2(l3);
                    if (b23 != null) {
                        h5cVar.users.add(getMessagesController().u1(b23));
                    }
                } else {
                    g5cVar.chats.add(Long.valueOf(-longValue3));
                }
            }
            nydVar2.rules.add(h5cVar);
            nydVar2.rules.add(g5cVar);
        }
        byte b4 = this.N;
        if (b4 == 0) {
            nydVar2.rules.add(new TLObject());
        } else if (b4 == 1) {
            nydVar2.rules.add(new b5c((byte) 2));
        } else if (b4 == 2) {
            nydVar2.rules.add(new TLObject());
        }
        byte b5 = this.N;
        if (b5 != 0) {
            if (b5 == 2) {
                c = 0;
            } else {
                c = 1;
            }
            if (this.I[c]) {
                nydVar2.rules.add(new b5c((byte) 1));
            }
        }
        byte b6 = this.N;
        if (this.J[b6]) {
            ArrayList<z4c> arrayList3 = nydVar2.rules;
            if (b6 == 0) {
                arrayList3.add(new b5c((byte) 3));
            } else {
                arrayList3.add(new b5c((byte) 0));
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(nydVar2, new RequestDelegate(this) {
            public final PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                switch (r3) {
                    case 0:
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b42 = r5;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b42) {
                                    case 0:
                                        privacyControlActivity22.M0(jxbVar2, tLObject2, atomicInteger42);
                                        return;
                                    default:
                                        privacyControlActivity22.N0(jxbVar2, tLObject2, atomicInteger42);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger4 = atomicInteger2;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b42 = r5;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b42) {
                                    case 0:
                                        privacyControlActivity22.M0(jxbVar2, tLObject2, atomicInteger42);
                                        return;
                                    default:
                                        privacyControlActivity22.N0(jxbVar2, tLObject2, atomicInteger42);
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
            final ?? tLMethod2 = new TLMethod();
            tLMethod2.settings = new TLObject();
            final qyb qybVar4 = getContactsController().b0;
            qyb qybVar5 = tLMethod2.settings;
            qybVar5.archive_and_mute_new_noncontact_peers = qybVar4.archive_and_mute_new_noncontact_peers;
            qybVar5.keep_archived_folders = qybVar4.keep_archived_folders;
            qybVar5.keep_archived_unmuted = qybVar4.keep_archived_unmuted;
            qybVar5.new_noncontact_peers_require_premium = qybVar4.new_noncontact_peers_require_premium;
            qybVar5.noncontact_peers_paid_stars = qybVar4.noncontact_peers_paid_stars;
            qybVar5.hide_read_marks = this.G0;
            qybVar5.display_gifts_button = qybVar4.display_gifts_button;
            atomicInteger = atomicInteger2;
            getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate(this) {
                public final PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (r5) {
                        case 0:
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final qyb qybVar6 = qybVar4;
                            final lyd lydVar = tLMethod2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    t8d c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    lyd lydVar2 = lydVar;
                                    qyb qybVar7 = qybVar6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b7) {
                                        case 0:
                                            if (qybVar7.display_gifts_button != lydVar2.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar2.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = lydVar2.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z2;
                                            qybVar7.display_gifts_button = z2;
                                            ivb ivbVar = qybVar7.disallowed_stargifts;
                                            ivb ivbVar2 = ivbVar;
                                            if (ivbVar == null) {
                                                ?? tLObject2 = new TLObject();
                                                qybVar7.disallowed_stargifts = tLObject2;
                                                ivbVar2 = tLObject2;
                                            }
                                            ivb ivbVar3 = lydVar2.settings.disallowed_stargifts;
                                            if (ivbVar3 != null) {
                                                qybVar7.flags |= 64;
                                                boolean z3 = ivbVar3.disallow_unlimited_stargifts;
                                                ivbVar2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity2.J0 = !z3;
                                                boolean z4 = ivbVar3.disallow_limited_stargifts;
                                                ivbVar2.disallow_limited_stargifts = z4;
                                                privacyControlActivity2.L0 = !z4;
                                                boolean z5 = ivbVar3.disallow_unique_stargifts;
                                                ivbVar2.disallow_unique_stargifts = z5;
                                                privacyControlActivity2.N0 = !z5;
                                                boolean z6 = ivbVar3.disallow_stargifts_from_channels;
                                                ivbVar2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity2.P0 = !z6;
                                                boolean z7 = ivbVar3.disallow_premium_gifts;
                                                ivbVar2.disallow_premium_gifts = z7;
                                                privacyControlActivity2.R0 = !z7;
                                            }
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            boolean z8 = lydVar2.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z8;
                                            qybVar7.hide_read_marks = z8;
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
                            final qyb qybVar7 = qybVar4;
                            final lyd lydVar2 = tLMethod2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    t8d c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    lyd lydVar22 = lydVar2;
                                    qyb qybVar72 = qybVar7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b7) {
                                        case 0:
                                            if (qybVar72.display_gifts_button != lydVar22.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar22.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = lydVar22.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            qybVar72.display_gifts_button = z2;
                                            ivb ivbVar = qybVar72.disallowed_stargifts;
                                            ivb ivbVar2 = ivbVar;
                                            if (ivbVar == null) {
                                                ?? tLObject2 = new TLObject();
                                                qybVar72.disallowed_stargifts = tLObject2;
                                                ivbVar2 = tLObject2;
                                            }
                                            ivb ivbVar3 = lydVar22.settings.disallowed_stargifts;
                                            if (ivbVar3 != null) {
                                                qybVar72.flags |= 64;
                                                boolean z3 = ivbVar3.disallow_unlimited_stargifts;
                                                ivbVar2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = ivbVar3.disallow_limited_stargifts;
                                                ivbVar2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = ivbVar3.disallow_unique_stargifts;
                                                ivbVar2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = ivbVar3.disallow_stargifts_from_channels;
                                                ivbVar2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = ivbVar3.disallow_premium_gifts;
                                                ivbVar2.disallow_premium_gifts = z7;
                                                privacyControlActivity22.R0 = !z7;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            boolean z8 = lydVar22.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z8;
                                            qybVar72.hide_read_marks = z8;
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
            final ?? tLMethod3 = new TLMethod();
            tLMethod3.settings = new TLObject();
            final qyb qybVar6 = getContactsController().b0;
            qyb qybVar7 = tLMethod3.settings;
            qybVar7.archive_and_mute_new_noncontact_peers = qybVar6.archive_and_mute_new_noncontact_peers;
            qybVar7.keep_archived_folders = qybVar6.keep_archived_folders;
            qybVar7.keep_archived_unmuted = qybVar6.keep_archived_unmuted;
            qybVar7.new_noncontact_peers_require_premium = qybVar6.new_noncontact_peers_require_premium;
            qybVar7.noncontact_peers_paid_stars = qybVar6.noncontact_peers_paid_stars;
            qybVar7.hide_read_marks = qybVar6.hide_read_marks;
            qybVar7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                qyb qybVar8 = tLMethod3.settings;
                qybVar8.flags |= 64;
                qybVar8.disallowed_stargifts = new TLObject();
                ivb ivbVar = tLMethod3.settings.disallowed_stargifts;
                ivbVar.disallow_unlimited_stargifts = !this.K0;
                ivbVar.disallow_limited_stargifts = !this.M0;
                ivbVar.disallow_unique_stargifts = !this.O0;
                ivbVar.disallow_premium_gifts = !this.S0;
            }
            getConnectionsManager().sendRequest(tLMethod3, new RequestDelegate(this) {
                public final PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, jxb jxbVar) {
                    switch (r5) {
                        case 0:
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final qyb qybVar62 = qybVar6;
                            final lyd lydVar = tLMethod3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    t8d c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    lyd lydVar22 = lydVar;
                                    qyb qybVar72 = qybVar62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b7) {
                                        case 0:
                                            if (qybVar72.display_gifts_button != lydVar22.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar22.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = lydVar22.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            qybVar72.display_gifts_button = z2;
                                            ivb ivbVar2 = qybVar72.disallowed_stargifts;
                                            ivb ivbVar22 = ivbVar2;
                                            if (ivbVar2 == null) {
                                                ?? tLObject2 = new TLObject();
                                                qybVar72.disallowed_stargifts = tLObject2;
                                                ivbVar22 = tLObject2;
                                            }
                                            ivb ivbVar3 = lydVar22.settings.disallowed_stargifts;
                                            if (ivbVar3 != null) {
                                                qybVar72.flags |= 64;
                                                boolean z3 = ivbVar3.disallow_unlimited_stargifts;
                                                ivbVar22.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = ivbVar3.disallow_limited_stargifts;
                                                ivbVar22.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = ivbVar3.disallow_unique_stargifts;
                                                ivbVar22.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = ivbVar3.disallow_stargifts_from_channels;
                                                ivbVar22.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = ivbVar3.disallow_premium_gifts;
                                                ivbVar22.disallow_premium_gifts = z7;
                                                privacyControlActivity22.R0 = !z7;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            boolean z8 = lydVar22.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z8;
                                            qybVar72.hide_read_marks = z8;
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
                            final qyb qybVar72 = qybVar6;
                            final lyd lydVar2 = tLMethod3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    t8d c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    lyd lydVar22 = lydVar2;
                                    qyb qybVar722 = qybVar72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b7) {
                                        case 0:
                                            if (qybVar722.display_gifts_button != lydVar22.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = lydVar22.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().r2(c2, false);
                                            }
                                            boolean z2 = lydVar22.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z2;
                                            qybVar722.display_gifts_button = z2;
                                            ivb ivbVar2 = qybVar722.disallowed_stargifts;
                                            ivb ivbVar22 = ivbVar2;
                                            if (ivbVar2 == null) {
                                                ?? tLObject2 = new TLObject();
                                                qybVar722.disallowed_stargifts = tLObject2;
                                                ivbVar22 = tLObject2;
                                            }
                                            ivb ivbVar3 = lydVar22.settings.disallowed_stargifts;
                                            if (ivbVar3 != null) {
                                                qybVar722.flags |= 64;
                                                boolean z3 = ivbVar3.disallow_unlimited_stargifts;
                                                ivbVar22.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.J0 = !z3;
                                                boolean z4 = ivbVar3.disallow_limited_stargifts;
                                                ivbVar22.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.L0 = !z4;
                                                boolean z5 = ivbVar3.disallow_unique_stargifts;
                                                ivbVar22.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.N0 = !z5;
                                                boolean z6 = ivbVar3.disallow_stargifts_from_channels;
                                                ivbVar22.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.P0 = !z6;
                                                boolean z7 = ivbVar3.disallow_premium_gifts;
                                                ivbVar22.disallow_premium_gifts = z7;
                                                privacyControlActivity22.R0 = !z7;
                                            }
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            boolean z8 = lydVar22.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z8;
                                            qybVar722.hide_read_marks = z8;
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

    public final boolean F0() {
        if (!this.O0 && !this.K0 && !this.M0) {
            return true;
        }
        return false;
    }

    public final boolean H0(boolean z) {
        if (this.b.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131743139, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131746303, null);
                alertDialog$Builder.j(rf6.M0(2131754169, null), new ms8(this, (byte) 0));
                alertDialog$Builder.g(rf6.M0(2131747112, null), new ms8(this, (byte) 2));
                showDialog(bfVar);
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
        ivb ivbVar;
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
            qyb qybVar = uv2.r(this.currentAccount).b0;
            b2 = (qybVar == null || !qybVar.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 0;
            this.N = b2;
            this.h = b2;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (qybVar != null && (qybVar.flags & 32) != 0) {
                long k = Utilities.k(qybVar.noncontact_peers_paid_stars, getMessagesController().r4.Z1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            } else {
                this.Q = 10L;
                this.P = 10L;
            }
            ArrayList v = uv2.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    ypc ypcVar = (ypc) v.get(i2);
                    if (ypcVar instanceof bqc) {
                        bqc bqcVar = (bqc) ypcVar;
                        int size = bqcVar.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = emg.f(i3, 1, -bqcVar.chats.get(i3).longValue(), this.L);
                        }
                    } else if (ypcVar instanceof fqc) {
                        this.L.addAll(((fqc) ypcVar).users);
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
        ArrayList v2 = uv2.r(this.currentAccount).v(i);
        if (v2 != null && v2.size() != 0) {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z7 = false;
            boolean z8 = false;
            char c2 = 65535;
            while (i4 < v2.size()) {
                ypc ypcVar2 = (ypc) v2.get(i4);
                if (ypcVar2 instanceof bqc) {
                    bqc bqcVar2 = (bqc) ypcVar2;
                    int size2 = bqcVar2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = emg.f(i5, 1, -bqcVar2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        bqcVar2 = bqcVar2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (ypcVar2 instanceof iqc) {
                        iqc iqcVar = (iqc) ypcVar2;
                        int i6 = 0;
                        for (int size3 = iqcVar.chats.size(); i6 < size3; size3 = size3) {
                            i6 = emg.f(i6, 1, -iqcVar.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (ypcVar2 instanceof fqc) {
                            this.L.addAll(((fqc) ypcVar2).users);
                        } else if (ypcVar2 instanceof kqc) {
                            this.M.addAll(((kqc) ypcVar2).users);
                        } else if (ypcVar2 instanceof eqc) {
                            z7 = true;
                        } else {
                            if (ypcVar2 instanceof aqc) {
                                bool = Boolean.TRUE;
                            } else if (ypcVar2 instanceof hqc) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z9 = ypcVar2 instanceof zpc;
                                if (!z9) {
                                    boolean z10 = ypcVar2 instanceof gqc;
                                    if (!z10 || z8) {
                                        if (ypcVar2 instanceof dqc) {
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
            soa soaVar = this.b;
            if (soaVar != null) {
                soaVar.a(false, false);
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
            ArrayList v3 = uv2.r(this.currentAccount).v(7);
            if (v3 != null && v3.size() != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    ypc ypcVar3 = (ypc) v3.get(i7);
                    if (ypcVar3 instanceof zpc) {
                        this.O = (byte) 0;
                        break;
                    } else if (ypcVar3 instanceof gqc) {
                        this.O = (byte) 2;
                        break;
                    } else if (ypcVar3 instanceof dqc) {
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
            qyb qybVar2 = getContactsController().b0;
            if (qybVar2 != null && qybVar2.hide_read_marks) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.F0 = z5;
            this.G0 = z5;
        }
        if (i == 12) {
            qyb qybVar3 = getContactsController().b0;
            if (qybVar3 != null && qybVar3.display_gifts_button) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.H0 = z4;
            this.I0 = z4;
            if (qybVar3 != null && (ivbVar = qybVar3.disallowed_stargifts) != null) {
                boolean z11 = !ivbVar.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !ivbVar.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !ivbVar.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !ivbVar.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !ivbVar.disallow_premium_gifts;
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
        pm.a4(this.c);
    }

    public final void J0() {
        qyb qybVar;
        ypc ypcVar;
        int i;
        int i2;
        this.b.b(false);
        int i3 = this.H;
        if ((i3 == 10 || i3 == 1 || i3 == 2) && this.N != 0 && (qybVar = uv2.r(this.currentAccount).b0) != null && (qybVar.new_noncontact_peers_require_premium || qybVar.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i4 = 0; i4 < 2; i4++) {
                int i5 = iArr[i4];
                ArrayList v = uv2.r(this.currentAccount).v(i5);
                if (i5 != i3) {
                    if (v != null) {
                        int size = v.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = v.get(i6);
                            i6++;
                            ypc ypcVar2 = (ypc) obj;
                            if (zpc.class.isInstance(ypcVar2)) {
                                ypcVar = (ypc) zpc.class.cast(ypcVar2);
                                break;
                            }
                        }
                    }
                    ypcVar = null;
                    if (ypcVar != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        if (i5 == 1) {
                            i = 2131752070;
                        } else {
                            i = 2131752072;
                        }
                        String M0 = rf6.M0(i, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        if (i5 == 1) {
                            i2 = 2131752071;
                        } else {
                            i2 = 2131752073;
                        }
                        bfVar.X = rf6.M0(i2, null);
                        alertDialog$Builder.j(rf6.M0(2131752069, null), new qi(this, i5, (byte) 19));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), new ms8(this, (byte) 1));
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

    public final void L0(jxb jxbVar, TLObject tLObject, boolean[] zArr) {
        if (jxbVar == null) {
            qed qedVar = (qed) tLObject;
            gg7.w1(this.currentAccount).o4(qedVar.users, false);
            gg7.w1(this.currentAccount).h4(qedVar.chats, false);
            uv2.r(this.currentAccount).M(13, qedVar.rules);
            pm.h3(new as8(this, zArr, (byte) 2));
            return;
        }
        T0();
    }

    public final void M0(jxb jxbVar, TLObject tLObject, AtomicInteger atomicInteger) {
        if (jxbVar == null) {
            uv2.r(this.currentAccount).M(7, ((qed) tLObject).rules);
            if (atomicInteger.decrementAndGet() == 0) {
                J0();
                return;
            }
            return;
        }
        j41.b0(this).f0(jxbVar, false);
    }

    public final void N0(jxb jxbVar, TLObject tLObject, AtomicInteger atomicInteger) {
        if (jxbVar == null) {
            qed qedVar = (qed) tLObject;
            gg7.w1(this.currentAccount).o4(qedVar.users, false);
            gg7.w1(this.currentAccount).h4(qedVar.chats, false);
            uv2.r(this.currentAccount).M(this.H, qedVar.rules);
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
        t8d c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 != null && (photo = c2.fallback_photo) != null) {
            c2.flags &= -4194305;
            c2.fallback_photo = null;
            getMessagesStorage().r2(c2, true);
            V0();
            Y0(true);
            x4c x4cVar = new x4c((byte) 0);
            x4cVar.id = photo.id;
            x4cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            x4cVar.file_reference = bArr;
            if (bArr == null) {
                x4cVar.file_reference = new byte[0];
            }
            gg7.w1(this.currentAccount).k0(x4cVar);
            ws7.f(this.currentAccount).k(ws7.e0, new Object[0]);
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
        dy0 dy0Var = dy0.APP_ERROR;
        if (i == this.currentPhotoForRestRow) {
            bf bfVar = sk.L(getParentActivity(), rf6.M0(2131745820, null), rf6.M0(2131745821, null), rf6.M0(2131745852, null), new ks8(this, (byte) 1), null).a;
            bfVar.show();
            bfVar.i();
            return;
        }
        byte b2 = 2;
        byte b3 = 0;
        r9 = false;
        boolean z3 = false;
        if (i == this.photoForRestRow) {
            hr5 hr5Var = this.x0;
            if (hr5Var != null) {
                hr5Var.n(false, new ud((byte) 10), new of8(this, (byte) 2), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
            }
        } else if (this.H == 10 && i == this.T && !getMessagesController().r4.F2.f && !getUserConfig().p()) {
            j41.b0(this).L(2131624228, rf6.M0(2131747303, null), pm.X2(rf6.M0(2131747304, null)), rf6.M0(2131747305, null), new ks8(this, (byte) 2)).j();
            dy0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            pm.F3(i3, view, null);
        } else if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            j41.b0(this).L(2131624228, rf6.M0(2131747303, null), pm.X2(rf6.M0(2131747304, null)), rf6.M0(2131747305, null), new ks8(this, (byte) 3)).j();
            dy0Var.a();
            int i4 = -this.T0;
            this.T0 = i4;
            pm.F3(i4, view, null);
        } else if (i != this.nobodyRow && i != this.everybodyRow && i != this.T && i != this.l0) {
            if (i != this.c0 && i != this.b0) {
                if (i != this.Y && i != this.X) {
                    if (i == this.g0) {
                        presentFragment(new PrivacyControlActivity(3, false));
                        return;
                    } else if (i == this.readRow) {
                        this.G0 = !this.G0;
                        W0();
                        ((vre) view).setChecked(this.G0);
                        return;
                    } else if (i == this.j0) {
                        presentFragment(new PremiumPreviewFragment(0, "lastseen"));
                        return;
                    } else if (i == this.showGiftIconRow) {
                        this.I0 = !this.I0;
                        W0();
                        ((vre) view).setChecked(this.I0);
                        return;
                    } else if (i == this.r0) {
                        if (this.M0 && !getUserConfig().p()) {
                            int i5 = -this.T0;
                            this.T0 = i5;
                            pm.F3(i5, view, null);
                            U0();
                            return;
                        }
                        boolean F0 = F0();
                        this.M0 = !this.M0;
                        W0();
                        vre vreVar = (vre) view;
                        vreVar.setChecked(this.M0);
                        if (this.M0 && !getUserConfig().p()) {
                            vreVar.setCheckBoxIcon(2131232544);
                        }
                        if (F0 != F0()) {
                            Y0(true);
                            pm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.q0) {
                        if (this.K0 && !getUserConfig().p()) {
                            int i6 = -this.T0;
                            this.T0 = i6;
                            pm.F3(i6, view, null);
                            U0();
                            return;
                        }
                        boolean F02 = F0();
                        this.K0 = !this.K0;
                        W0();
                        vre vreVar2 = (vre) view;
                        vreVar2.setChecked(this.K0);
                        if (this.K0 && !getUserConfig().p()) {
                            vreVar2.setCheckBoxIcon(2131232544);
                        }
                        if (F02 != F0()) {
                            Y0(true);
                            pm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.s0) {
                        if (this.O0 && !getUserConfig().p()) {
                            int i7 = -this.T0;
                            this.T0 = i7;
                            pm.F3(i7, view, null);
                            U0();
                            return;
                        }
                        boolean F03 = F0();
                        this.O0 = !this.O0;
                        W0();
                        vre vreVar3 = (vre) view;
                        vreVar3.setChecked(this.O0);
                        if (this.O0 && !getUserConfig().p()) {
                            vreVar3.setCheckBoxIcon(2131232544);
                        }
                        if (F03 != F0()) {
                            Y0(true);
                            pm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.t0) {
                        if (this.Q0 && !getUserConfig().p()) {
                            int i8 = -this.T0;
                            this.T0 = i8;
                            pm.F3(i8, view, null);
                            U0();
                            return;
                        }
                        boolean F04 = F0();
                        this.Q0 = !this.Q0;
                        W0();
                        vre vreVar4 = (vre) view;
                        vreVar4.setChecked(this.Q0);
                        if (this.Q0 && !getUserConfig().p()) {
                            vreVar4.setCheckBoxIcon(2131232544);
                        }
                        if (F04 != F0()) {
                            Y0(true);
                            pm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.u0) {
                        if (this.S0 && !getUserConfig().p()) {
                            int i9 = -this.T0;
                            this.T0 = i9;
                            pm.F3(i9, view, null);
                            U0();
                            return;
                        }
                        boolean F05 = F0();
                        this.S0 = !this.S0;
                        W0();
                        vre vreVar5 = (vre) view;
                        vreVar5.setChecked(this.S0);
                        if (this.S0 && !getUserConfig().p()) {
                            vreVar5.setCheckBoxIcon(2131232544);
                        }
                        if (F05 != F0()) {
                            Y0(true);
                            pm.a4(this.c);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (this.H == 12 && F0()) {
                    int i10 = -this.T0;
                    this.T0 = i10;
                    pm.F3(i10, view, null);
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
                    mg5 mg5Var = new mg5(bundle);
                    if (this.H == 10) {
                        mg5Var.P = rf6.M0(2131745822, null);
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
                            mg5Var.A0(arrayList, z2, z3);
                            mg5Var.x = new tp3(i, this, z);
                            mg5Var.i0 = true;
                            presentFragment(mg5Var);
                            return;
                        }
                    }
                    z2 = false;
                    if (z) {
                        z3 = true;
                    }
                    mg5Var.A0(arrayList, z2, z3);
                    mg5Var.x = new tp3(i, this, z);
                    mg5Var.i0 = true;
                    presentFragment(mg5Var);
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
        } else if (this.H == 12 && F0()) {
            int i11 = -this.T0;
            this.T0 = i11;
            pm.F3(i11, view, null);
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
            c41.e();
            W0();
            Y0(true);
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            jsd jsdVar = (jsd) tLObject;
            t8d c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= 4194304;
            c2.fallback_photo = jsdVar.photo;
            getMessagesStorage().r2(c2, true);
            ws7.f(this.currentAccount).k(ws7.e0, new Object[0]);
            TLRPC.PhotoSize y = le4.y(jsdVar.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(jsdVar.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                le4.I(this.currentAccount);
                File M = le4.M(y, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String l = loa.l(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.e(y.location));
            }
            if (y2 != null && this.C0 != null) {
                le4.I(this.currentAccount);
                File M2 = le4.M(y2, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.C0.location, null, true, true).renameTo(M2);
            }
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new gq8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                bf bfVar = alertDialog$Builder.a;
                if (i == 1) {
                    bfVar.X = rf6.M0(2131742190, null);
                } else {
                    bfVar.X = rf6.M0(2131751608, null);
                }
                bfVar.V = rf6.M0(2131689472, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), new ga8(this, g1, (byte) 15));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                return;
            }
        }
        E0();
    }

    public final void S0() {
        b58 b58Var;
        b58 b58Var2 = this.d;
        if (b58Var2 != null) {
            ((z77) b58Var2.f).k.fwd_from.from_id = new TLObject();
            byte b = this.N;
            if (b == 0) {
                String M0 = rf6.M0(2131746368, null);
                wj5 wj5Var = this.e;
                if (wj5Var != null) {
                    wj5Var.v(M0);
                }
                b58Var = this.d;
                ((z77) b58Var.f).k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = rf6.M0(2131746364, null);
                wj5 wj5Var2 = this.e;
                if (wj5Var2 != null) {
                    wj5Var2.v(M02);
                }
                b58Var = this.d;
                ((z77) b58Var.f).k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = rf6.M0(2131746369, null);
                wj5 wj5Var3 = this.e;
                if (wj5Var3 != null) {
                    wj5Var3.v(M03);
                }
                b58Var = this.d;
                ((z77) b58Var.f).k.fwd_from.from_id.user_id = 1L;
            }
            ((hc2) b58Var.c).P1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131746371, null);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        showDialog(bfVar);
    }

    public final void U0() {
        j41.b0(this).L(2131624228, rf6.M0(2131747303, null), pm.X2(rf6.M0(2131747304, null)), rf6.M0(2131747305, null), new ks8(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        rre rreVar = this.z0;
        if (rreVar != null) {
            if (this.C0 == null) {
                rreVar.getTextView().k(rf6.a0("SetPhotoForRest", null, 2131745040, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                rreVar.getTextView().k(rf6.a0("UpdatePhotoForRest", null, 2131743230, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        wf0 wf0Var = this.A0;
        if (wf0Var != null && (photoSize = this.C0) != null) {
            TLRPC.Photo photo = this.D0;
            if (photo != null) {
                wf0Var.n(tq5.j(photoSize, photo), "50_50", null, zhf.h(this.currentAccount).f());
            } else {
                wf0Var.n(tq5.e(photoSize.location), "50_50", null, zhf.h(this.currentAccount).f());
            }
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        b58 b58Var;
        if (this.e != null && (b58Var = this.d) != null && this.fragmentView != null) {
            if (b58Var.getParent() == this.c && this.d.isAttachedToWindow()) {
                b58 b58Var2 = this.d;
                int[] iArr = this.f;
                b58Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                this.fragmentView.getLocationInWindow(iArr);
                this.e.z(((hc2) this.d.c).getForwardNameCenterX() + ((hc2) this.d.c).getLeft() + (i - iArr[0]), pm.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
                return;
            }
            this.e.f(false);
        }
    }

    public final void Y0(boolean z) {
        qs8 qs8Var;
        int i;
        ArrayList arrayList;
        byte b;
        rc9 W;
        byte b2;
        boolean z2;
        byte b3;
        boolean z3;
        t8d c2;
        if (z) {
            qs8Var = new qs8(this);
            qs8Var.e(qs8Var.b);
            qs8Var.a = this.w0;
        } else {
            qs8Var = null;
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
        if (i2 == 11 && (c2 = getMessagesController().c2(getUserConfig().e())) != null && c2.birthday == null) {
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
        if (getMessagesController().r4.c2.f && this.H == 10) {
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
        ts8 ts8Var = this.a;
        if (ts8Var != null) {
            if (z) {
                int childCount = this.c.getChildCount();
                for (int i28 = 0; i28 < childCount; i28++) {
                    View childAt = this.c.getChildAt(i28);
                    if (childAt instanceof h79) {
                        rb9 rb9Var = this.c;
                        View I = rb9Var.I(childAt);
                        if (I == null) {
                            W = null;
                        } else {
                            W = rb9Var.W(I);
                        }
                        if (W != null) {
                            int b5 = W.b();
                            h79 h79Var = (h79) childAt;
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
                                h79Var.a(z3, true);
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
                                h79Var.a(z2, true);
                            }
                        }
                    }
                }
                qs8Var.e(qs8Var.c);
                f48.a(qs8Var, true).c(this.a);
                pm.a4(this.c);
                return;
            }
            ts8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.qb));
        hashSet.add(Integer.valueOf(ave.pb));
        hashSet.add(Integer.valueOf(ave.ob));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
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
            this.d = new b58(this, context);
        }
        this.simpleActionBar.setBackButtonImage(2131231249);
        if (i == 6) {
            this.simpleActionBar.setTitle(rf6.M0(2131746323, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(rf6.M0(2131746370, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(rf6.M0(2131746310, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(rf6.M0(2131746400, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(rf6.M0(2131746337, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(rf6.M0(2131746333, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(rf6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(rf6.M0(2131746350, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(rf6.M0(2131746291, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(rf6.M0(2131746348, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(rf6.M0(2131746343, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(rf6.M0(2131746393, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(rf6.M0(2131746362, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 3));
        this.simpleActionBar.E();
        soa D = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new ts8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.c = rb9Var;
        rb9Var.z1();
        this.c.setLayoutManager(new l86(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((ad3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, g2i.c(-1.0f, -1));
        if (this.d != null) {
            wj5 wj5Var = new wj5(context, 1);
            wj5Var.r(true);
            wj5Var.h = pm.M(250.0f);
            wj5Var.d = -1L;
            wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            wj5Var.a0 = false;
            this.e = wj5Var;
            wj5Var.setPadding(pm.M(19.0f), 0, pm.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, g2i.e(-1, 150, 55));
            this.c.l(new q87(this, (byte) 11));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new si4(this, (byte) 26));
        ps8 ps8Var = new ps8(this);
        ps8Var.n(350L);
        ps8Var.o(t43.h);
        ps8Var.C = false;
        this.c.setItemAnimator(ps8Var);
        S0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b58 b58Var;
        if (i == ws7.m0) {
            I0();
        } else if (i == ws7.r4) {
            this.c.n1();
        } else if (i == ws7.I4 && (b58Var = this.d) != null) {
            b58Var.invalidate();
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pc));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qc));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lb));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ob));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ld));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qb));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.dc));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Zd));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yb));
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
        ws7.f(this.currentAccount).b(this, ws7.m0);
        ws7.e().b(this, ws7.I4);
        ws7.e().b(this, ws7.r4);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.m0);
        ws7.e().n(this, ws7.I4);
        ws7.e().n(this, ws7.r4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        hr5 hr5Var = this.x0;
        if (hr5Var != null) {
            hr5Var.i();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        Y0(false);
        hr5 hr5Var = this.x0;
        if (hr5Var != null) {
            hr5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            b58 b58Var = this.d;
            if (b58Var != null) {
                b58Var.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}
