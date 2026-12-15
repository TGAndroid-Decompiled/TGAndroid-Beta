package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class zec implements cnc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public zec(Object obj, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = tLObject;
    }

    @Override
    public final void a(Object obj) {
        ?? r0;
        String a0;
        byte b = this.a;
        b95 b95Var = null;
        boolean z = true;
        long j = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                lfc lfcVar = (lfc) obj3;
                db7 db7Var = (db7) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = db7Var.k;
                message.summaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                lfcVar.getMessagesStorage().c2(j, db7Var.k);
                uv7.f(lfcVar.currentAccount).k(131, db7Var, Boolean.TRUE);
                return;
            case 1:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                Long l = (Long) obj;
                bm.r((w93) obj2);
                if (!dataSettingsActivity.W && System.currentTimeMillis() - j <= 120) {
                    z = false;
                }
                dataSettingsActivity.W = z;
                dataSettingsActivity.Y = l.longValue();
                dataSettingsActivity.X = false;
                if (dataSettingsActivity.a != null && (r0 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r0 == true ? 1 : 0);
                    return;
                }
                return;
            case 2:
                Runnable runnable = (Runnable) obj;
                ((de) obj2).r(150L);
                om3 om3Var = ((ll3) obj3).b;
                Boolean bool = om3Var.H.bot_participant;
                if (bool != null && bool.booleanValue()) {
                    om3Var.getMessagesController().k(this.b, om3Var.getMessagesController().X1(Long.valueOf(om3Var.I)), null, om3Var, false, runnable, new oe(runnable, (byte) 12));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 3:
                h05 h05Var = (h05) obj3;
                h05Var.d(j).c = (ArrayList) obj;
                h05Var.f(j, (TL_payments.TL_StarGiftAuctionState) obj2);
                return;
            case 4:
                cnc cncVar = (cnc) obj2;
                b95 b95Var2 = (b95) obj;
                if (j == ((s95) obj3).l()) {
                    b95Var = b95Var2;
                }
                cncVar.a(b95Var);
                return;
            case 5:
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                ((ij7) obj3).run();
                if (!((Boolean) obj).booleanValue()) {
                    g18.g(j);
                    g18.s(2131749479, tL_messageActionStarGiftOnchainOffer.gift);
                    return;
                }
                return;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                String str = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    a0 = ki6.a0(null, null, 2131749471, str, y18.n(j));
                } else {
                    a0 = ki6.a0(null, null, 2131749551, str);
                }
                y18.x(tL_starGiftUnique, a0, null);
                return;
            case 7:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj3).G2((Context) obj2, j, (TL_payments.connectedBotStarRef) obj);
                return;
            case 8:
                v4b v4bVar = (v4b) obj3;
                oj7 oj7Var = (oj7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < oj7Var.n4.g2.f()) {
                    ji1 G0 = oj7Var.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new bfc(v4bVar, tL_premium_boostsStatus, j2, oj7Var, (byte) 8));
                    return;
                }
                v4bVar.b2.setLoading(false);
                v4bVar.x2(true);
                return;
            default:
                xhb xhbVar = (xhb) obj3;
                ypc ypcVar = (ypc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!xhbVar.h && xhbVar.p == ypcVar) {
                    StringBuilder sb = new StringBuilder("Dictation: captions: ");
                    sb.append(arrayList.size());
                    sb.append(" chunks kept, read in ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    ss9.r(" ms", sb);
                    xhbVar.q = arrayList;
                    xhbVar.r = true;
                    xhbVar.a();
                    xhbVar.m();
                    return;
                }
                return;
        }
    }

    public zec(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
