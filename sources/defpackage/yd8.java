package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yd8 implements View.OnClickListener {
    public final byte a;
    public final de8 b;

    public yd8(de8 de8Var, byte b) {
        this.a = b;
        this.b = de8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        de8 de8Var = this.b;
        switch (b) {
            case 0:
                ie8 ie8Var = de8Var.x;
                qeb qebVar = ie8Var.o1.b;
                if (qebVar != null) {
                    qebVar.a();
                    ie8Var.b1();
                }
                de8 de8Var2 = ie8Var.T0;
                if (de8Var2 != null) {
                    de8Var2.a();
                    return;
                }
                return;
            case 1:
                ie8 ie8Var2 = de8Var.x;
                ie8Var2.o0();
                de8 de8Var3 = ie8Var2.T0;
                if (de8Var3 != null) {
                    de8Var3.a();
                    return;
                }
                return;
            case 2:
                de8Var.x.d3.b();
                return;
            case 3:
                ie8 ie8Var3 = de8Var.x;
                dy6.d0(ie8Var3.c2).R1(ie8Var3.b1);
                ie8Var3.s1.l0(ie8Var3.b1, true, false);
                de8 de8Var4 = ie8Var3.T0;
                if (de8Var4 != null) {
                    de8Var4.a();
                    return;
                }
                return;
            case 4:
                ie8 ie8Var4 = de8Var.x;
                ie8Var4.U0(ie8Var4.b1);
                de8 de8Var5 = ie8Var4.T0;
                if (de8Var5 != null) {
                    de8Var5.a();
                    return;
                }
                return;
            case 5:
                ie8 ie8Var5 = de8Var.x;
                ie8Var5.U0(ie8Var5.b1);
                de8 de8Var6 = ie8Var5.T0;
                if (de8Var6 != null) {
                    de8Var6.a();
                    return;
                }
                return;
            case 6:
                ie8 ie8Var6 = de8Var.x;
                ie8Var6.G0();
                de8 de8Var7 = ie8Var6.T0;
                if (de8Var7 != null) {
                    de8Var7.a();
                    return;
                }
                return;
            case 7:
                ie8 ie8Var7 = de8Var.x;
                bm.g(ie8Var7.o1.b());
                ie8Var7.C0();
                de8 de8Var8 = ie8Var7.T0;
                if (de8Var8 != null) {
                    de8Var8.a();
                    return;
                }
                return;
            case 8:
                ie8 ie8Var8 = de8Var.x;
                ie8Var8.N0(false);
                de8 de8Var9 = ie8Var8.T0;
                if (de8Var9 != null) {
                    de8Var9.a();
                    return;
                }
                return;
            case 9:
                ie8 ie8Var9 = de8Var.x;
                he8 he8Var = ie8Var9.o1;
                he8Var.a.translated = false;
                cfb cfbVar = xi7.s1(ie8Var9.c2).O1().k;
                TL_stories.StoryItem storyItem = he8Var.a;
                cfbVar.k(storyItem.dialogId, storyItem);
                ie8Var9.Z();
                ie8Var9.W0(false);
                de8 de8Var10 = ie8Var9.T0;
                if (de8Var10 != null) {
                    de8Var10.a();
                    return;
                }
                return;
            case 10:
                ie8 ie8Var10 = de8Var.x;
                he8 he8Var2 = ie8Var10.o1;
                he8Var2.a.translated = true;
                ie8Var10.Z();
                ee8 ee8Var = ie8Var10.q1;
                if (ee8Var != null) {
                    zkb zkbVar = ((qkb) ee8Var).d;
                    zkbVar.Z0 = true;
                    zkbVar.U();
                }
                cfb cfbVar2 = xi7.s1(ie8Var10.c2).O1().k;
                TL_stories.StoryItem storyItem2 = he8Var2.a;
                cfbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                td8 td8Var = new td8(de8Var, (byte) 0);
                ndc ndcVar = xi7.s1(ie8Var10.c2).l4;
                TL_stories.StoryItem storyItem3 = he8Var2.a;
                gu guVar = new gu(td8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = ndcVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = dcc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        guVar.run();
                    } else if (hashSet.contains(obj)) {
                        guVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = ndc.E(C0);
                        ndcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new uo0(ndcVar, storyItem3, C0, obj, guVar, tL_textWithEntities, (byte) 6));
                    }
                }
                ie8Var10.W0(false);
                ie8Var10.H2 = true;
                ie8Var10.k0.E(true);
                de8 de8Var11 = ie8Var10.T0;
                if (de8Var11 != null) {
                    de8Var11.a();
                    return;
                }
                return;
            case 11:
                ie8 ie8Var11 = de8Var.x;
                ie8Var11.G0();
                de8 de8Var12 = ie8Var11.T0;
                if (de8Var12 != null) {
                    de8Var12.a();
                    return;
                }
                return;
            case 12:
                ie8 ie8Var12 = de8Var.x;
                bm.g(ie8Var12.o1.b());
                ie8Var12.C0();
                de8 de8Var13 = ie8Var12.T0;
                if (de8Var13 != null) {
                    de8Var13.a();
                    return;
                }
                return;
            case 13:
                ie8 ie8Var13 = de8Var.x;
                ie8Var13.N0(false);
                de8 de8Var14 = ie8Var13.T0;
                if (de8Var14 != null) {
                    de8Var14.a();
                    return;
                }
                return;
            case 14:
                sf6 sf6Var = sf6.N;
                if (sf6Var != null) {
                    sf6Var.H();
                }
                de8 de8Var15 = de8Var.x.T0;
                if (de8Var15 != null) {
                    de8Var15.a();
                    return;
                }
                return;
            default:
                de8Var.x.e3.b();
                return;
        }
    }
}
