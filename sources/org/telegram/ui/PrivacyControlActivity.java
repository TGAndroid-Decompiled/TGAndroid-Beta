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
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements uv7, nu5 {
    public cg0 A0;
    public zv2 B0;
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
    public aw8 a;
    public int a0;
    public pta b;
    public int b0;
    public kf9 c;
    public int c0;
    private int currentPhotoForRestRow;
    public bw8 d;
    public int d0;
    public ym5 e;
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
    public final ou5 x0;
    public final boolean[] y;
    public pa9 y0;
    public tfe z0;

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
            hx2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            ou5 ou5Var = new ou5(0, true, true);
            this.x0 = ou5Var;
            ou5Var.a = this;
            ou5Var.b = this;
            rzc c2 = getMessagesController().c2(getUserConfig().n);
            if (n6f.s(c2) && (y = og4.y(c2.fallback_photo.sizes, 1000, false, null, false)) != null) {
                this.C0 = y;
                this.D0 = c2.fallback_photo;
            }
        }
    }

    @Override
    public final boolean B() {
        return false;
    }

    public final void F0() {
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
                    qmd qmdVar = new qmd();
                    qmdVar.key = g6c.inputPrivacyKeyNoPaidMessages;
                    qmdVar.rules.add(new TLObject());
                    if (this.N != 0 && this.L.size() > 0) {
                        n6c n6cVar = new n6c();
                        k6c k6cVar = new k6c();
                        for (int i2 = 0; i2 < this.L.size(); i2++) {
                            Long l = (Long) this.L.get(i2);
                            long longValue = l.longValue();
                            if (fj3.D(longValue)) {
                                qzc b2 = gj7.w1(this.currentAccount).b2(l);
                                if (b2 != null) {
                                    n6cVar.users.add(gj7.w1(this.currentAccount).u1(b2));
                                }
                            } else {
                                k6cVar.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        qmdVar.rules.add(n6cVar);
                        qmdVar.rules.add(k6cVar);
                    }
                    getConnectionsManager().sendRequest(qmdVar, new eh7(this, zArr, (byte) 12));
                }
            }
            ?? tLMethod = new TLMethod();
            tLMethod.settings = new TLObject();
            x0c x0cVar = getContactsController().b0;
            if (x0cVar != null) {
                x0c x0cVar2 = tLMethod.settings;
                x0cVar2.flags = x0cVar.flags;
                x0cVar2.disallowed_stargifts = x0cVar.disallowed_stargifts;
                x0cVar2.archive_and_mute_new_noncontact_peers = x0cVar.archive_and_mute_new_noncontact_peers;
                x0cVar2.noncontact_peers_paid_stars = x0cVar.noncontact_peers_paid_stars;
                x0cVar2.keep_archived_folders = x0cVar.keep_archived_folders;
                x0cVar2.keep_archived_unmuted = x0cVar.keep_archived_unmuted;
                x0cVar2.hide_read_marks = x0cVar.hide_read_marks;
            }
            byte b = this.N;
            x0c x0cVar3 = tLMethod.settings;
            if (b == 3) {
                x0cVar3.flags |= 32;
                x0cVar3.noncontact_peers_paid_stars = this.Q;
                x0cVar3.new_noncontact_peers_require_premium = false;
            } else {
                x0cVar3.flags |= 32;
                x0cVar3.noncontact_peers_paid_stars = 0L;
                if (b == 2) {
                    z = true;
                }
                x0cVar3.new_noncontact_peers_require_premium = z;
            }
            getConnectionsManager().sendRequest(tLMethod, new rv0(this, zArr, x0cVar, (Object) tLMethod, (byte) 16));
            return;
        }
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        qmd qmdVar2 = new qmd();
        if (i == 6) {
            qmdVar2.key = g6c.inputPrivacyKeyPhoneNumber;
            if (this.N == 1) {
                qmd qmdVar3 = new qmd();
                qmdVar3.key = g6c.inputPrivacyKeyAddedByPhone;
                byte b3 = this.O;
                ArrayList<h6c> arrayList2 = qmdVar3.rules;
                if (b3 == 0) {
                    arrayList2.add(new TLObject());
                } else {
                    arrayList2.add(new TLObject());
                }
                atomicInteger2.incrementAndGet();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(qmdVar3, new RequestDelegate(this) {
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
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b4 = r5;
                                        AtomicInteger atomicInteger4 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b4) {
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
                                nm.h3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b4 = r5;
                                        AtomicInteger atomicInteger42 = atomicInteger4;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b4) {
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
            qmdVar2.key = g6c.inputPrivacyKeyForwards;
        } else if (i == 4) {
            qmdVar2.key = g6c.inputPrivacyKeyProfilePhoto;
        } else if (i == 9) {
            qmdVar2.key = g6c.inputPrivacyKeyAbout;
        } else if (i == 14) {
            qmdVar2.key = g6c.inputPrivacyKeySavedMusic;
        } else if (i == 3) {
            qmdVar2.key = g6c.inputPrivacyKeyPhoneP2P;
        } else if (i == 2) {
            qmdVar2.key = g6c.inputPrivacyKeyPhoneCall;
        } else if (i == 1) {
            qmdVar2.key = g6c.inputPrivacyKeyChatInvite;
        } else if (i == 8) {
            qmdVar2.key = g6c.inputPrivacyKeyVoiceMessages;
        } else if (i == 11) {
            qmdVar2.key = g6c.inputPrivacyKeyBirthday;
        } else if (i == 12) {
            qmdVar2.key = g6c.inputPrivacyKeyStarGiftsAutoSave;
        } else {
            qmdVar2.key = g6c.inputPrivacyKeyStatusTimestamp;
        }
        if (this.N != 0 && this.L.size() > 0) {
            n6c n6cVar2 = new n6c();
            k6c k6cVar2 = new k6c();
            for (int i3 = 0; i3 < this.L.size(); i3++) {
                Long l2 = (Long) this.L.get(i3);
                long longValue2 = l2.longValue();
                if (fj3.D(longValue2)) {
                    qzc b22 = gj7.w1(this.currentAccount).b2(l2);
                    if (b22 != null) {
                        n6cVar2.users.add(gj7.w1(this.currentAccount).u1(b22));
                    }
                } else {
                    k6cVar2.chats.add(Long.valueOf(-longValue2));
                }
            }
            qmdVar2.rules.add(n6cVar2);
            qmdVar2.rules.add(k6cVar2);
        }
        if (this.N != 1 && this.M.size() > 0) {
            p6c p6cVar = new p6c();
            o6c o6cVar = new o6c();
            for (int i4 = 0; i4 < this.M.size(); i4++) {
                Long l3 = (Long) this.M.get(i4);
                long longValue3 = l3.longValue();
                if (fj3.D(longValue3)) {
                    qzc b23 = getMessagesController().b2(l3);
                    if (b23 != null) {
                        p6cVar.users.add(getMessagesController().u1(b23));
                    }
                } else {
                    o6cVar.chats.add(Long.valueOf(-longValue3));
                }
            }
            qmdVar2.rules.add(p6cVar);
            qmdVar2.rules.add(o6cVar);
        }
        byte b4 = this.N;
        if (b4 == 0) {
            qmdVar2.rules.add(new TLObject());
        } else if (b4 == 1) {
            qmdVar2.rules.add(new j6c((byte) 2));
        } else if (b4 == 2) {
            qmdVar2.rules.add(new TLObject());
        }
        byte b5 = this.N;
        if (b5 != 0) {
            if (b5 == 2) {
                c = 0;
            } else {
                c = 1;
            }
            if (this.I[c]) {
                qmdVar2.rules.add(new j6c((byte) 1));
            }
        }
        byte b6 = this.N;
        if (this.J[b6]) {
            ArrayList<h6c> arrayList3 = qmdVar2.rules;
            if (b6 == 0) {
                arrayList3.add(new j6c((byte) 3));
            } else {
                arrayList3.add(new j6c((byte) 0));
            }
        }
        atomicInteger2.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(qmdVar2, new RequestDelegate(this) {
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
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b42 = r5;
                                AtomicInteger atomicInteger42 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b42) {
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
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b42 = r5;
                                AtomicInteger atomicInteger42 = atomicInteger4;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b42) {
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
            final ?? tLMethod2 = new TLMethod();
            tLMethod2.settings = new TLObject();
            final x0c x0cVar4 = getContactsController().b0;
            x0c x0cVar5 = tLMethod2.settings;
            x0cVar5.archive_and_mute_new_noncontact_peers = x0cVar4.archive_and_mute_new_noncontact_peers;
            x0cVar5.keep_archived_folders = x0cVar4.keep_archived_folders;
            x0cVar5.keep_archived_unmuted = x0cVar4.keep_archived_unmuted;
            x0cVar5.new_noncontact_peers_require_premium = x0cVar4.new_noncontact_peers_require_premium;
            x0cVar5.noncontact_peers_paid_stars = x0cVar4.noncontact_peers_paid_stars;
            x0cVar5.hide_read_marks = this.G0;
            x0cVar5.display_gifts_button = x0cVar4.display_gifts_button;
            atomicInteger = atomicInteger2;
            getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate(this) {
                public final PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (r5) {
                        case 0:
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final x0c x0cVar6 = x0cVar4;
                            final omd omdVar = tLMethod2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    rzc c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    omd omdVar2 = omdVar;
                                    x0c x0cVar7 = x0cVar6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b7) {
                                        case 0:
                                            boolean z2 = omdVar2.settings.hide_read_marks;
                                            privacyControlActivity2.F0 = z2;
                                            x0cVar7.hide_read_marks = z2;
                                            if (atomicInteger4.decrementAndGet() == 0) {
                                                privacyControlActivity2.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (x0cVar7.display_gifts_button != omdVar2.settings.display_gifts_button && (c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar2.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z3 = omdVar2.settings.display_gifts_button;
                                            privacyControlActivity2.H0 = z3;
                                            x0cVar7.display_gifts_button = z3;
                                            lyb lybVar = x0cVar7.disallowed_stargifts;
                                            lyb lybVar2 = lybVar;
                                            if (lybVar == null) {
                                                ?? tLObject2 = new TLObject();
                                                x0cVar7.disallowed_stargifts = tLObject2;
                                                lybVar2 = tLObject2;
                                            }
                                            lyb lybVar3 = omdVar2.settings.disallowed_stargifts;
                                            if (lybVar3 != null) {
                                                x0cVar7.flags |= 64;
                                                boolean z4 = lybVar3.disallow_unlimited_stargifts;
                                                lybVar2.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity2.J0 = !z4;
                                                boolean z5 = lybVar3.disallow_limited_stargifts;
                                                lybVar2.disallow_limited_stargifts = z5;
                                                privacyControlActivity2.L0 = !z5;
                                                boolean z6 = lybVar3.disallow_unique_stargifts;
                                                lybVar2.disallow_unique_stargifts = z6;
                                                privacyControlActivity2.N0 = !z6;
                                                boolean z7 = lybVar3.disallow_stargifts_from_channels;
                                                lybVar2.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity2.P0 = !z7;
                                                boolean z8 = lybVar3.disallow_premium_gifts;
                                                lybVar2.disallow_premium_gifts = z8;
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
                            final x0c x0cVar7 = x0cVar4;
                            final omd omdVar2 = tLMethod2;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    rzc c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    omd omdVar22 = omdVar2;
                                    x0c x0cVar72 = x0cVar7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b7) {
                                        case 0:
                                            boolean z2 = omdVar22.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z2;
                                            x0cVar72.hide_read_marks = z2;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (x0cVar72.display_gifts_button != omdVar22.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar22.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z3 = omdVar22.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z3;
                                            x0cVar72.display_gifts_button = z3;
                                            lyb lybVar = x0cVar72.disallowed_stargifts;
                                            lyb lybVar2 = lybVar;
                                            if (lybVar == null) {
                                                ?? tLObject2 = new TLObject();
                                                x0cVar72.disallowed_stargifts = tLObject2;
                                                lybVar2 = tLObject2;
                                            }
                                            lyb lybVar3 = omdVar22.settings.disallowed_stargifts;
                                            if (lybVar3 != null) {
                                                x0cVar72.flags |= 64;
                                                boolean z4 = lybVar3.disallow_unlimited_stargifts;
                                                lybVar2.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity22.J0 = !z4;
                                                boolean z5 = lybVar3.disallow_limited_stargifts;
                                                lybVar2.disallow_limited_stargifts = z5;
                                                privacyControlActivity22.L0 = !z5;
                                                boolean z6 = lybVar3.disallow_unique_stargifts;
                                                lybVar2.disallow_unique_stargifts = z6;
                                                privacyControlActivity22.N0 = !z6;
                                                boolean z7 = lybVar3.disallow_stargifts_from_channels;
                                                lybVar2.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity22.P0 = !z7;
                                                boolean z8 = lybVar3.disallow_premium_gifts;
                                                lybVar2.disallow_premium_gifts = z8;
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
            final ?? tLMethod3 = new TLMethod();
            tLMethod3.settings = new TLObject();
            final x0c x0cVar6 = getContactsController().b0;
            x0c x0cVar7 = tLMethod3.settings;
            x0cVar7.archive_and_mute_new_noncontact_peers = x0cVar6.archive_and_mute_new_noncontact_peers;
            x0cVar7.keep_archived_folders = x0cVar6.keep_archived_folders;
            x0cVar7.keep_archived_unmuted = x0cVar6.keep_archived_unmuted;
            x0cVar7.new_noncontact_peers_require_premium = x0cVar6.new_noncontact_peers_require_premium;
            x0cVar7.noncontact_peers_paid_stars = x0cVar6.noncontact_peers_paid_stars;
            x0cVar7.hide_read_marks = x0cVar6.hide_read_marks;
            x0cVar7.display_gifts_button = this.I0;
            if (getUserConfig().p()) {
                x0c x0cVar8 = tLMethod3.settings;
                x0cVar8.flags |= 64;
                x0cVar8.disallowed_stargifts = new TLObject();
                lyb lybVar = tLMethod3.settings.disallowed_stargifts;
                lybVar.disallow_unlimited_stargifts = !this.K0;
                lybVar.disallow_limited_stargifts = !this.M0;
                lybVar.disallow_unique_stargifts = !this.O0;
                lybVar.disallow_premium_gifts = !this.S0;
            }
            getConnectionsManager().sendRequest(tLMethod3, new RequestDelegate(this) {
                public final PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (r5) {
                        case 0:
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final x0c x0cVar62 = x0cVar6;
                            final omd omdVar = tLMethod3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    rzc c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger3;
                                    omd omdVar22 = omdVar;
                                    x0c x0cVar72 = x0cVar62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b7) {
                                        case 0:
                                            boolean z2 = omdVar22.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z2;
                                            x0cVar72.hide_read_marks = z2;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (x0cVar72.display_gifts_button != omdVar22.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar22.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z3 = omdVar22.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z3;
                                            x0cVar72.display_gifts_button = z3;
                                            lyb lybVar2 = x0cVar72.disallowed_stargifts;
                                            lyb lybVar22 = lybVar2;
                                            if (lybVar2 == null) {
                                                ?? tLObject2 = new TLObject();
                                                x0cVar72.disallowed_stargifts = tLObject2;
                                                lybVar22 = tLObject2;
                                            }
                                            lyb lybVar3 = omdVar22.settings.disallowed_stargifts;
                                            if (lybVar3 != null) {
                                                x0cVar72.flags |= 64;
                                                boolean z4 = lybVar3.disallow_unlimited_stargifts;
                                                lybVar22.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity22.J0 = !z4;
                                                boolean z5 = lybVar3.disallow_limited_stargifts;
                                                lybVar22.disallow_limited_stargifts = z5;
                                                privacyControlActivity22.L0 = !z5;
                                                boolean z6 = lybVar3.disallow_unique_stargifts;
                                                lybVar22.disallow_unique_stargifts = z6;
                                                privacyControlActivity22.N0 = !z6;
                                                boolean z7 = lybVar3.disallow_stargifts_from_channels;
                                                lybVar22.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity22.P0 = !z7;
                                                boolean z8 = lybVar3.disallow_premium_gifts;
                                                lybVar22.disallow_premium_gifts = z8;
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
                            final x0c x0cVar72 = x0cVar6;
                            final omd omdVar2 = tLMethod3;
                            final AtomicInteger atomicInteger4 = atomicInteger;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    rzc c2;
                                    byte b7 = r5;
                                    AtomicInteger atomicInteger42 = atomicInteger4;
                                    omd omdVar22 = omdVar2;
                                    x0c x0cVar722 = x0cVar72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b7) {
                                        case 0:
                                            boolean z2 = omdVar22.settings.hide_read_marks;
                                            privacyControlActivity22.F0 = z2;
                                            x0cVar722.hide_read_marks = z2;
                                            if (atomicInteger42.decrementAndGet() == 0) {
                                                privacyControlActivity22.J0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (x0cVar722.display_gifts_button != omdVar22.settings.display_gifts_button && (c2 = privacyControlActivity22.getMessagesController().c2(privacyControlActivity22.getUserConfig().e())) != null) {
                                                c2.display_gifts_button = omdVar22.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().q2(c2, false);
                                            }
                                            boolean z3 = omdVar22.settings.display_gifts_button;
                                            privacyControlActivity22.H0 = z3;
                                            x0cVar722.display_gifts_button = z3;
                                            lyb lybVar2 = x0cVar722.disallowed_stargifts;
                                            lyb lybVar22 = lybVar2;
                                            if (lybVar2 == null) {
                                                ?? tLObject2 = new TLObject();
                                                x0cVar722.disallowed_stargifts = tLObject2;
                                                lybVar22 = tLObject2;
                                            }
                                            lyb lybVar3 = omdVar22.settings.disallowed_stargifts;
                                            if (lybVar3 != null) {
                                                x0cVar722.flags |= 64;
                                                boolean z4 = lybVar3.disallow_unlimited_stargifts;
                                                lybVar22.disallow_unlimited_stargifts = z4;
                                                privacyControlActivity22.J0 = !z4;
                                                boolean z5 = lybVar3.disallow_limited_stargifts;
                                                lybVar22.disallow_limited_stargifts = z5;
                                                privacyControlActivity22.L0 = !z5;
                                                boolean z6 = lybVar3.disallow_unique_stargifts;
                                                lybVar22.disallow_unique_stargifts = z6;
                                                privacyControlActivity22.N0 = !z6;
                                                boolean z7 = lybVar3.disallow_stargifts_from_channels;
                                                lybVar22.disallow_stargifts_from_channels = z7;
                                                privacyControlActivity22.P0 = !z7;
                                                boolean z8 = lybVar3.disallow_premium_gifts;
                                                lybVar22.disallow_premium_gifts = z8;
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
                String M0 = ki6.M0(2131743175, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131746336, null);
                alertDialog$Builder.j(ki6.M0(2131754169, null), new sv8(this, (byte) 0));
                alertDialog$Builder.g(ki6.M0(2131747145, null), new sv8(this, (byte) 2));
                showDialog(zeVar);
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
        lyb lybVar;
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
            x0c x0cVar = hx2.r(this.currentAccount).b0;
            b2 = (x0cVar == null || !x0cVar.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 0;
            this.N = b2;
            this.h = b2;
            this.M = new ArrayList();
            this.L = new ArrayList();
            if (x0cVar != null && (x0cVar.flags & 32) != 0) {
                long k = Utilities.k(x0cVar.noncontact_peers_paid_stars, getMessagesController().r4.X1.f(), 1L);
                this.Q = k;
                this.P = k;
                this.N = (byte) 3;
                this.h = (byte) 3;
            } else {
                this.Q = 10L;
                this.P = 10L;
            }
            ArrayList v = hx2.r(this.currentAccount).v(13);
            this.L = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    kkc kkcVar = (kkc) v.get(i2);
                    if (kkcVar instanceof nkc) {
                        nkc nkcVar = (nkc) kkcVar;
                        int size = nkcVar.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = fhg.f(i3, 1, -nkcVar.chats.get(i3).longValue(), this.L);
                        }
                    } else if (kkcVar instanceof rkc) {
                        this.L.addAll(((rkc) kkcVar).users);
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
        ArrayList v2 = hx2.r(this.currentAccount).v(i);
        if (v2 != null && v2.size() != 0) {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z7 = false;
            boolean z8 = false;
            char c2 = 65535;
            while (i4 < v2.size()) {
                kkc kkcVar2 = (kkc) v2.get(i4);
                if (kkcVar2 instanceof nkc) {
                    nkc nkcVar2 = (nkc) kkcVar2;
                    int size2 = nkcVar2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = fhg.f(i5, 1, -nkcVar2.chats.get(i5).longValue(), this.L);
                        zArr6 = zArr;
                        v2 = v2;
                        nkcVar2 = nkcVar2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (kkcVar2 instanceof ukc) {
                        ukc ukcVar = (ukc) kkcVar2;
                        int i6 = 0;
                        for (int size3 = ukcVar.chats.size(); i6 < size3; size3 = size3) {
                            i6 = fhg.f(i6, 1, -ukcVar.chats.get(i6).longValue(), this.M);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (kkcVar2 instanceof rkc) {
                            this.L.addAll(((rkc) kkcVar2).users);
                        } else if (kkcVar2 instanceof wkc) {
                            this.M.addAll(((wkc) kkcVar2).users);
                        } else if (kkcVar2 instanceof qkc) {
                            z7 = true;
                        } else {
                            if (kkcVar2 instanceof mkc) {
                                bool = Boolean.TRUE;
                            } else if (kkcVar2 instanceof tkc) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z9 = kkcVar2 instanceof lkc;
                                if (!z9) {
                                    boolean z10 = kkcVar2 instanceof skc;
                                    if (!z10 || z8) {
                                        if (kkcVar2 instanceof pkc) {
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
            pta ptaVar = this.b;
            if (ptaVar != null) {
                ptaVar.a(false, false);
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
            ArrayList v3 = hx2.r(this.currentAccount).v(7);
            if (v3 != null && v3.size() != 0) {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    kkc kkcVar3 = (kkc) v3.get(i7);
                    if (kkcVar3 instanceof lkc) {
                        this.O = (byte) 0;
                        break;
                    } else if (kkcVar3 instanceof skc) {
                        this.O = (byte) 2;
                        break;
                    } else if (kkcVar3 instanceof pkc) {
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
            x0c x0cVar2 = getContactsController().b0;
            if (x0cVar2 != null && x0cVar2.hide_read_marks) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.F0 = z5;
            this.G0 = z5;
        }
        if (i == 12) {
            x0c x0cVar3 = getContactsController().b0;
            if (x0cVar3 != null && x0cVar3.display_gifts_button) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.H0 = z4;
            this.I0 = z4;
            if (x0cVar3 != null && (lybVar = x0cVar3.disallowed_stargifts) != null) {
                boolean z11 = !lybVar.disallow_unlimited_stargifts;
                this.K0 = z11;
                this.J0 = z11;
                boolean z12 = !lybVar.disallow_limited_stargifts;
                this.M0 = z12;
                this.L0 = z12;
                boolean z13 = !lybVar.disallow_unique_stargifts;
                this.O0 = z13;
                this.N0 = z13;
                boolean z14 = !lybVar.disallow_stargifts_from_channels;
                this.Q0 = z14;
                this.P0 = z14;
                boolean z15 = !lybVar.disallow_premium_gifts;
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
        nm.a4(this.c);
    }

    public final void J0() {
        x0c x0cVar;
        kkc kkcVar;
        int i;
        int i2;
        this.b.b(false);
        int i3 = this.H;
        if ((i3 == 10 || i3 == 1 || i3 == 2) && this.N != 0 && (x0cVar = hx2.r(this.currentAccount).b0) != null && (x0cVar.new_noncontact_peers_require_premium || x0cVar.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i4 = 0; i4 < 2; i4++) {
                int i5 = iArr[i4];
                ArrayList v = hx2.r(this.currentAccount).v(i5);
                if (i5 != i3) {
                    if (v != null) {
                        int size = v.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = v.get(i6);
                            i6++;
                            kkc kkcVar2 = (kkc) obj;
                            if (lkc.class.isInstance(kkcVar2)) {
                                kkcVar = (kkc) lkc.class.cast(kkcVar2);
                                break;
                            }
                        }
                    }
                    kkcVar = null;
                    if (kkcVar != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        if (i5 == 1) {
                            i = 2131752070;
                        } else {
                            i = 2131752072;
                        }
                        String M0 = ki6.M0(i, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        if (i5 == 1) {
                            i2 = 2131752071;
                        } else {
                            i2 = 2131752073;
                        }
                        zeVar.X = ki6.M0(i2, null);
                        alertDialog$Builder.j(ki6.M0(2131752069, null), new oi(this, i5, (byte) 19));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), new sv8(this, (byte) 1));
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
            u3d u3dVar = (u3d) tLObject;
            gj7.w1(this.currentAccount).q4(u3dVar.users, false);
            gj7.w1(this.currentAccount).j4(u3dVar.chats, false);
            hx2.r(this.currentAccount).M(13, u3dVar.rules);
            nm.h3(new nd8(this, zArr, (byte) 27));
            return;
        }
        T0();
    }

    public final void M0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error == null) {
            hx2.r(this.currentAccount).M(7, ((u3d) tLObject).rules);
            if (atomicInteger.decrementAndGet() == 0) {
                J0();
                return;
            }
            return;
        }
        u41.b0(this).g0(tL_error, false);
    }

    public final void N0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error == null) {
            u3d u3dVar = (u3d) tLObject;
            gj7.w1(this.currentAccount).q4(u3dVar.users, false);
            gj7.w1(this.currentAccount).j4(u3dVar.chats, false);
            hx2.r(this.currentAccount).M(this.H, u3dVar.rules);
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
        rzc c2 = getMessagesController().c2(getUserConfig().n);
        if (c2 != null && (photo = c2.fallback_photo) != null) {
            c2.flags &= -4194305;
            c2.fallback_photo = null;
            getMessagesStorage().q2(c2, true);
            V0();
            Y0(true);
            f6c f6cVar = new f6c((byte) 0);
            f6cVar.id = photo.id;
            f6cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            f6cVar.file_reference = bArr;
            if (bArr == null) {
                f6cVar.file_reference = new byte[0];
            }
            gj7.w1(this.currentAccount).k0(f6cVar);
            yv7.f(this.currentAccount).k(yv7.e0, new Object[0]);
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
        oy0 oy0Var = oy0.APP_ERROR;
        if (i == this.currentPhotoForRestRow) {
            ze zeVar = qk.L(getParentActivity(), ki6.M0(2131745853, null), ki6.M0(2131745854, null), ki6.M0(2131745885, null), new pv8(this, (byte) 1), null).a;
            zeVar.show();
            zeVar.i();
            return;
        }
        byte b2 = 2;
        byte b3 = 0;
        r9 = false;
        boolean z3 = false;
        if (i == this.photoForRestRow) {
            ou5 ou5Var = this.x0;
            if (ou5Var != null) {
                ou5Var.n(false, new sd((byte) 10), new ri8(this, (byte) 2), 0);
                this.y0.I(0);
                this.y0.L(43);
                this.z0.e.d();
            }
        } else if (this.H == 10 && i == this.T && !getMessagesController().r4.D2.f && !getUserConfig().p()) {
            u41.b0(this).L(2131624228, ki6.M0(2131747336, null), nm.X2(ki6.M0(2131747337, null)), ki6.M0(2131747338, null), new pv8(this, (byte) 2)).j();
            oy0Var.a();
            int i3 = -this.T0;
            this.T0 = i3;
            nm.F3(i3, view, null);
        } else if (this.H == 8 && ((i == this.T || i == this.nobodyRow) && !getUserConfig().p())) {
            u41.b0(this).L(2131624228, ki6.M0(2131747336, null), nm.X2(ki6.M0(2131747337, null)), ki6.M0(2131747338, null), new pv8(this, (byte) 3)).j();
            oy0Var.a();
            int i4 = -this.T0;
            this.T0 = i4;
            nm.F3(i4, view, null);
        } else if (i != this.nobodyRow && i != this.everybodyRow && i != this.T && i != this.l0) {
            if (i != this.c0 && i != this.b0) {
                if (i != this.Y && i != this.X) {
                    if (i == this.g0) {
                        presentFragment(new PrivacyControlActivity(3, false));
                        return;
                    } else if (i == this.readRow) {
                        this.G0 = !this.G0;
                        W0();
                        ((xfe) view).setChecked(this.G0);
                        return;
                    } else if (i == this.j0) {
                        presentFragment(new PremiumPreviewFragment(0, "lastseen"));
                        return;
                    } else if (i == this.showGiftIconRow) {
                        this.I0 = !this.I0;
                        W0();
                        ((xfe) view).setChecked(this.I0);
                        return;
                    } else if (i == this.r0) {
                        if (this.M0 && !getUserConfig().p()) {
                            int i5 = -this.T0;
                            this.T0 = i5;
                            nm.F3(i5, view, null);
                            U0();
                            return;
                        }
                        boolean G0 = G0();
                        this.M0 = !this.M0;
                        W0();
                        xfe xfeVar = (xfe) view;
                        xfeVar.setChecked(this.M0);
                        if (this.M0 && !getUserConfig().p()) {
                            xfeVar.setCheckBoxIcon(2131232544);
                        }
                        if (G0 != G0()) {
                            Y0(true);
                            nm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.q0) {
                        if (this.K0 && !getUserConfig().p()) {
                            int i6 = -this.T0;
                            this.T0 = i6;
                            nm.F3(i6, view, null);
                            U0();
                            return;
                        }
                        boolean G02 = G0();
                        this.K0 = !this.K0;
                        W0();
                        xfe xfeVar2 = (xfe) view;
                        xfeVar2.setChecked(this.K0);
                        if (this.K0 && !getUserConfig().p()) {
                            xfeVar2.setCheckBoxIcon(2131232544);
                        }
                        if (G02 != G0()) {
                            Y0(true);
                            nm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.s0) {
                        if (this.O0 && !getUserConfig().p()) {
                            int i7 = -this.T0;
                            this.T0 = i7;
                            nm.F3(i7, view, null);
                            U0();
                            return;
                        }
                        boolean G03 = G0();
                        this.O0 = !this.O0;
                        W0();
                        xfe xfeVar3 = (xfe) view;
                        xfeVar3.setChecked(this.O0);
                        if (this.O0 && !getUserConfig().p()) {
                            xfeVar3.setCheckBoxIcon(2131232544);
                        }
                        if (G03 != G0()) {
                            Y0(true);
                            nm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.t0) {
                        if (this.Q0 && !getUserConfig().p()) {
                            int i8 = -this.T0;
                            this.T0 = i8;
                            nm.F3(i8, view, null);
                            U0();
                            return;
                        }
                        boolean G04 = G0();
                        this.Q0 = !this.Q0;
                        W0();
                        xfe xfeVar4 = (xfe) view;
                        xfeVar4.setChecked(this.Q0);
                        if (this.Q0 && !getUserConfig().p()) {
                            xfeVar4.setCheckBoxIcon(2131232544);
                        }
                        if (G04 != G0()) {
                            Y0(true);
                            nm.a4(this.c);
                            return;
                        }
                        return;
                    } else if (i == this.u0) {
                        if (this.S0 && !getUserConfig().p()) {
                            int i9 = -this.T0;
                            this.T0 = i9;
                            nm.F3(i9, view, null);
                            U0();
                            return;
                        }
                        boolean G05 = G0();
                        this.S0 = !this.S0;
                        W0();
                        xfe xfeVar5 = (xfe) view;
                        xfeVar5.setChecked(this.S0);
                        if (this.S0 && !getUserConfig().p()) {
                            xfeVar5.setCheckBoxIcon(2131232544);
                        }
                        if (G05 != G0()) {
                            Y0(true);
                            nm.a4(this.c);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (this.H == 12 && G0()) {
                    int i10 = -this.T0;
                    this.T0 = i10;
                    nm.F3(i10, view, null);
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
                    jj5 jj5Var = new jj5(bundle);
                    if (this.H == 10) {
                        jj5Var.P = ki6.M0(2131745855, null);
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
                            jj5Var.B0(arrayList, z2, z3);
                            jj5Var.x = new ir3(i, this, z);
                            jj5Var.i0 = true;
                            presentFragment(jj5Var);
                            return;
                        }
                    }
                    z2 = false;
                    if (z) {
                        z3 = true;
                    }
                    jj5Var.B0(arrayList, z2, z3);
                    jj5Var.x = new ir3(i, this, z);
                    jj5Var.i0 = true;
                    presentFragment(jj5Var);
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
            nm.F3(i11, view, null);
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
            n41.e();
            W0();
            Y0(true);
        }
    }

    public final void Q0(TLObject tLObject) {
        if (tLObject != null) {
            vgd vgdVar = (vgd) tLObject;
            rzc c2 = getMessagesController().c2(getUserConfig().n);
            c2.flags |= 4194304;
            c2.fallback_photo = vgdVar.photo;
            getMessagesStorage().q2(c2, true);
            yv7.f(this.currentAccount).k(yv7.e0, new Object[0]);
            TLRPC.PhotoSize y = og4.y(vgdVar.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(vgdVar.photo.sizes, 1000, false, null, false);
            if (y != null && this.C0 != null) {
                og4.I(this.currentAccount);
                File M = og4.M(y, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.C0, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.C0.location.volume_id);
                sb.append("_");
                String k = emb.k(sb, this.C0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                xt5.z().P(k, emb.k(sb2, y.location.local_id, "@50_50"), yt5.e(y.location));
            }
            if (y2 != null && this.C0 != null) {
                og4.I(this.currentAccount);
                File M2 = og4.M(y2, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.C0.location, null, true, true).renameTo(M2);
            }
        }
    }

    public final void R0() {
        if (getParentActivity() == null) {
            return;
        }
        int i = this.H;
        if (i == 10 && this.N == 3 && !getUserConfig().p()) {
            showDialog(new lt8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.N != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ze zeVar = alertDialog$Builder.a;
                if (i == 1) {
                    zeVar.X = ki6.M0(2131742227, null);
                } else {
                    zeVar.X = ki6.M0(2131751608, null);
                }
                zeVar.V = ki6.M0(2131689472, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), new ed8(this, g1, (byte) 15));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                return;
            }
        }
        F0();
    }

    public final void S0() {
        bw8 bw8Var;
        bw8 bw8Var2 = this.d;
        if (bw8Var2 != null) {
            bw8Var2.e.k.fwd_from.from_id = new TLObject();
            byte b = this.N;
            if (b == 0) {
                String M0 = ki6.M0(2131746401, null);
                ym5 ym5Var = this.e;
                if (ym5Var != null) {
                    ym5Var.v(M0);
                }
                bw8Var = this.d;
                bw8Var.e.k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = ki6.M0(2131746397, null);
                ym5 ym5Var2 = this.e;
                if (ym5Var2 != null) {
                    ym5Var2.v(M02);
                }
                bw8Var = this.d;
                bw8Var.e.k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = ki6.M0(2131746402, null);
                ym5 ym5Var3 = this.e;
                if (ym5Var3 != null) {
                    ym5Var3.v(M03);
                }
                bw8Var = this.d;
                bw8Var.e.k.fwd_from.from_id.user_id = 1L;
            }
            bw8Var.b.N1();
        }
    }

    public final void T0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131746404, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        showDialog(zeVar);
    }

    public final void U0() {
        u41.b0(this).L(2131624228, ki6.M0(2131747336, null), nm.X2(ki6.M0(2131747337, null)), ki6.M0(2131747338, null), new pv8(this, (byte) 0)).j();
    }

    public final void V0() {
        TLRPC.PhotoSize photoSize;
        tfe tfeVar = this.z0;
        if (tfeVar != null) {
            if (this.C0 == null) {
                tfeVar.getTextView().k(ki6.a0("SetPhotoForRest", null, 2131745073, new Object[0]));
                this.z0.setNeedDivider(false);
            } else {
                tfeVar.getTextView().k(ki6.a0("UpdatePhotoForRest", null, 2131743266, new Object[0]));
                this.z0.setNeedDivider(true);
            }
        }
        cg0 cg0Var = this.A0;
        if (cg0Var != null && (photoSize = this.C0) != null) {
            TLRPC.Photo photo = this.D0;
            if (photo != null) {
                cg0Var.m(yt5.i(photoSize, photo), "50_50", null, b6f.h(this.currentAccount).f());
            } else {
                cg0Var.m(yt5.e(photoSize.location), "50_50", null, b6f.h(this.currentAccount).f());
            }
        }
    }

    public final void W0() {
        this.b.a(K0(), true);
    }

    public final void X0() {
        bw8 bw8Var;
        if (this.e != null && (bw8Var = this.d) != null && this.fragmentView != null) {
            if (bw8Var.getParent() == this.c && this.d.isAttachedToWindow()) {
                bw8 bw8Var2 = this.d;
                int[] iArr = this.f;
                bw8Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                this.fragmentView.getLocationInWindow(iArr);
                this.e.z(this.d.b.getForwardNameCenterX() + this.d.b.getLeft() + (i - iArr[0]), nm.M(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
                return;
            }
            this.e.f(false);
        }
    }

    public final void Y0(boolean z) {
        wv8 wv8Var;
        int i;
        ArrayList arrayList;
        byte b;
        kg9 W;
        byte b2;
        boolean z2;
        byte b3;
        boolean z3;
        rzc c2;
        if (z) {
            wv8Var = new wv8(this);
            wv8Var.e(wv8Var.b);
            wv8Var.a = this.w0;
        } else {
            wv8Var = null;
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
        if (getMessagesController().r4.a2.f && this.H == 10) {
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
            if (this.H == 0 && !getMessagesController().T3()) {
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
        aw8 aw8Var = this.a;
        if (aw8Var != null) {
            if (z) {
                int childCount = this.c.getChildCount();
                for (int i28 = 0; i28 < childCount; i28++) {
                    View childAt = this.c.getChildAt(i28);
                    if (childAt instanceof wa9) {
                        kf9 kf9Var = this.c;
                        View I = kf9Var.I(childAt);
                        if (I == null) {
                            W = null;
                        } else {
                            W = kf9Var.W(I);
                        }
                        if (W != null) {
                            int b5 = W.b();
                            wa9 wa9Var = (wa9) childAt;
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
                                wa9Var.a(z3, true);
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
                                wa9Var.a(z2, true);
                            }
                        }
                    }
                }
                wv8Var.e(wv8Var.c);
                s2f.b(wv8Var, true).c(this.a);
                nm.a4(this.c);
                return;
            }
            aw8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.qb));
        hashSet.add(Integer.valueOf(aje.pb));
        hashSet.add(Integer.valueOf(aje.ob));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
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
            this.d = new bw8(this, context);
        }
        this.simpleActionBar.setBackButtonImage(2131231249);
        if (i == 6) {
            this.simpleActionBar.setTitle(ki6.M0(2131746356, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(ki6.M0(2131746403, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(ki6.M0(2131746343, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(ki6.M0(2131746433, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(ki6.M0(2131746370, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(ki6.M0(2131746366, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ki6.M0(2131752539, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ki6.M0(2131746383, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(ki6.M0(2131746324, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(ki6.M0(2131746381, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(ki6.M0(2131746376, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(ki6.M0(2131746426, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(ki6.M0(2131746395, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 0));
        this.simpleActionBar.E();
        pta D = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        this.b = D;
        D.a(K0(), false);
        this.a = new aw8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.c = kf9Var;
        kf9Var.z1();
        this.c.setLayoutManager(new tb6(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((qe3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, nqh.c(-1.0f, -1));
        if (this.d != null) {
            ym5 ym5Var = new ym5(context, 1);
            ym5Var.r(true);
            ym5Var.h = nm.M(250.0f);
            ym5Var.d = -1L;
            ym5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            ym5Var.a0 = false;
            this.e = ym5Var;
            ym5Var.setPadding(nm.M(19.0f), 0, nm.M(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c, null);
            frameLayout.addView(this.e, nqh.e(-1, 150, 55));
            this.c.l(new rc7(this, (byte) 10));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new dl4(this, (byte) 26));
        vv8 vv8Var = new vv8(this);
        vv8Var.n(350L);
        vv8Var.o(h63.h);
        vv8Var.C = false;
        this.c.setItemAnimator(vv8Var);
        S0();
        return this.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bw8 bw8Var;
        if (i == yv7.m0) {
            I0();
        } else if (i == yv7.r4) {
            this.c.n1();
        } else if (i == yv7.I4 && (bw8Var = this.d) != null) {
            bw8Var.invalidate();
        }
    }

    @Override
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Pc));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qc));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Fd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Lb));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Jd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ob));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ld));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qb));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.dc));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Zd));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yb));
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
        yv7.f(this.currentAccount).b(this, yv7.m0);
        yv7.e().b(this, yv7.I4);
        yv7.e().b(this, yv7.r4);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.m0);
        yv7.e().n(this, yv7.I4);
        yv7.e().n(this, yv7.r4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ou5 ou5Var = this.x0;
        if (ou5Var != null) {
            ou5Var.i();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        Y0(false);
        ou5 ou5Var = this.x0;
        if (ou5Var != null) {
            ou5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            bw8 bw8Var = this.d;
            if (bw8Var != null) {
                bw8Var.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void p(final p3c p3cVar, final p3c p3cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.C0 = photoSize3;
                privacyControlActivity.D0 = null;
                privacyControlActivity.V0();
                p3c p3cVar3 = p3cVar;
                p3c p3cVar4 = p3cVar2;
                if (p3cVar3 != null || p3cVar4 != null) {
                    ?? tLMethod = new TLMethod();
                    if (p3cVar3 != null) {
                        tLMethod.file = p3cVar3;
                        tLMethod.flags |= 1;
                    }
                    if (p3cVar4 != null) {
                        tLMethod.video = p3cVar4;
                        int i = tLMethod.flags;
                        tLMethod.video_start_ts = d;
                        tLMethod.flags = i | 6;
                    }
                    TLRPC.VideoSize videoSize2 = videoSize;
                    if (videoSize2 != null) {
                        tLMethod.video_emoji_markup = videoSize2;
                        tLMethod.flags |= 16;
                    }
                    tLMethod.fallback = true;
                    tLMethod.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(tLMethod, new wj5(privacyControlActivity, (byte) 18));
                    qzc qzcVar = new qzc();
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    qzcVar.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_small = photoSize3.location;
                    tL_userProfilePhoto.photo_big = photoSize.location;
                    qzcVar.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    qzcVar.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    qzcVar.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    u41.b0(privacyControlActivity).V(Collections.singletonList(qzcVar), ki6.M0(2131746830, null), null, null).j();
                }
                privacyControlActivity.Y0(false);
            }
        });
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void N(float f) {
    }

    @Override
    public final void V(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}
