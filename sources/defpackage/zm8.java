package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_translateText;
public final class zm8 implements View.OnClickListener {
    public final byte a;
    public final en8 b;

    public zm8(en8 en8Var, byte b) {
        this.a = b;
        this.b = en8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                jn8 jn8Var = en8Var.x;
                tpb tpbVar = jn8Var.s1.b;
                if (tpbVar != null) {
                    tpbVar.a();
                    jn8Var.b1();
                }
                en8 en8Var2 = jn8Var.X0;
                if (en8Var2 != null) {
                    en8Var2.a();
                    return;
                }
                return;
            case 1:
                jn8 jn8Var2 = en8Var.x;
                jn8Var2.o0();
                en8 en8Var3 = jn8Var2.X0;
                if (en8Var3 != null) {
                    en8Var3.a();
                    return;
                }
                return;
            case 2:
                en8Var.x.h3.b();
                return;
            case 3:
                jn8 jn8Var3 = en8Var.x;
                x57.e0(jn8Var3.g2).S1(jn8Var3.f1);
                jn8Var3.w1.l0(jn8Var3.f1, true, false);
                en8 en8Var4 = jn8Var3.X0;
                if (en8Var4 != null) {
                    en8Var4.a();
                    return;
                }
                return;
            case 4:
                jn8 jn8Var4 = en8Var.x;
                jn8Var4.U0(jn8Var4.f1);
                en8 en8Var5 = jn8Var4.X0;
                if (en8Var5 != null) {
                    en8Var5.a();
                    return;
                }
                return;
            case 5:
                jn8 jn8Var5 = en8Var.x;
                jn8Var5.U0(jn8Var5.f1);
                en8 en8Var6 = jn8Var5.X0;
                if (en8Var6 != null) {
                    en8Var6.a();
                    return;
                }
                return;
            case 6:
                jn8 jn8Var6 = en8Var.x;
                jn8Var6.G0();
                en8 en8Var7 = jn8Var6.X0;
                if (en8Var7 != null) {
                    en8Var7.a();
                    return;
                }
                return;
            case 7:
                jn8 jn8Var7 = en8Var.x;
                cn.g(jn8Var7.s1.b());
                jn8Var7.C0();
                en8 en8Var8 = jn8Var7.X0;
                if (en8Var8 != null) {
                    en8Var8.a();
                    return;
                }
                return;
            case 8:
                jn8 jn8Var8 = en8Var.x;
                jn8Var8.N0(false);
                en8 en8Var9 = jn8Var8.X0;
                if (en8Var9 != null) {
                    en8Var9.a();
                    return;
                }
                return;
            case 9:
                jn8 jn8Var9 = en8Var.x;
                in8 in8Var = jn8Var9.s1;
                in8Var.a.translated = false;
                fqb fqbVar = pq7.v1(jn8Var9.g2).R1().k;
                TL_stories.StoryItem storyItem = in8Var.a;
                fqbVar.k(storyItem.dialogId, storyItem);
                jn8Var9.Z();
                jn8Var9.W0(false);
                en8 en8Var10 = jn8Var9.X0;
                if (en8Var10 != null) {
                    en8Var10.a();
                    return;
                }
                return;
            case 10:
                jn8 jn8Var10 = en8Var.x;
                in8 in8Var2 = jn8Var10.s1;
                in8Var2.a.translated = true;
                jn8Var10.Z();
                fn8 fn8Var = jn8Var10.u1;
                if (fn8Var != null) {
                    lwb lwbVar = ((cwb) fn8Var).d;
                    lwbVar.c1 = true;
                    lwbVar.U();
                }
                fqb fqbVar2 = pq7.v1(jn8Var10.g2).R1().k;
                TL_stories.StoryItem storyItem2 = in8Var2.a;
                fqbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                vm8 vm8Var = new vm8(en8Var, (byte) 0);
                hqc hqcVar = pq7.v1(jn8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = in8Var2.a;
                jv jvVar = new jv(vm8Var, currentTimeMillis, (byte) 26);
                HashSet hashSet = hqcVar.O;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String D0 = voc.D0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, D0)) {
                        jvVar.run();
                    } else if (hashSet.contains(obj)) {
                        jvVar.run();
                    } else {
                        hashSet.add(obj);
                        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
                        tLMethod_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tLMethod_messages_translateText.text.add(tL_textWithEntities);
                        tLMethod_messages_translateText.to_lang = hqc.E(D0);
                        hqcVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new lq0(hqcVar, storyItem3, D0, obj, jvVar, tL_textWithEntities, (byte) 7));
                    }
                }
                jn8Var10.W0(false);
                jn8Var10.L2 = true;
                jn8Var10.o0.E(true);
                en8 en8Var11 = jn8Var10.X0;
                if (en8Var11 != null) {
                    en8Var11.a();
                    return;
                }
                return;
            case 11:
                jn8 jn8Var11 = en8Var.x;
                jn8Var11.G0();
                en8 en8Var12 = jn8Var11.X0;
                if (en8Var12 != null) {
                    en8Var12.a();
                    return;
                }
                return;
            case 12:
                jn8 jn8Var12 = en8Var.x;
                cn.g(jn8Var12.s1.b());
                jn8Var12.C0();
                en8 en8Var13 = jn8Var12.X0;
                if (en8Var13 != null) {
                    en8Var13.a();
                    return;
                }
                return;
            case 13:
                jn8 jn8Var13 = en8Var.x;
                jn8Var13.N0(false);
                en8 en8Var14 = jn8Var13.X0;
                if (en8Var14 != null) {
                    en8Var14.a();
                    return;
                }
                return;
            case 14:
                fn6 fn6Var = fn6.Q;
                if (fn6Var != null) {
                    fn6Var.H();
                }
                en8 en8Var15 = en8Var.x.X0;
                if (en8Var15 != null) {
                    en8Var15.a();
                    return;
                }
                return;
            default:
                en8Var.x.i3.b();
                return;
        }
    }
}
