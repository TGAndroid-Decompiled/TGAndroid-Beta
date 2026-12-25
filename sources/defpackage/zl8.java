package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_translateText;
public final class zl8 implements View.OnClickListener {
    public final byte a;
    public final em8 b;

    public zl8(em8 em8Var, byte b) {
        this.a = b;
        this.b = em8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        em8 em8Var = this.b;
        switch (b) {
            case 0:
                jm8 jm8Var = em8Var.x;
                tob tobVar = jm8Var.s1.b;
                if (tobVar != null) {
                    tobVar.a();
                    jm8Var.b1();
                }
                em8 em8Var2 = jm8Var.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                    return;
                }
                return;
            case 1:
                jm8 jm8Var2 = em8Var.x;
                jm8Var2.o0();
                em8 em8Var3 = jm8Var2.X0;
                if (em8Var3 != null) {
                    em8Var3.a();
                    return;
                }
                return;
            case 2:
                em8Var.x.h3.b();
                return;
            case 3:
                jm8 jm8Var3 = em8Var.x;
                i57.e0(jm8Var3.g2).S1(jm8Var3.f1);
                jm8Var3.w1.l0(jm8Var3.f1, true, false);
                em8 em8Var4 = jm8Var3.X0;
                if (em8Var4 != null) {
                    em8Var4.a();
                    return;
                }
                return;
            case 4:
                jm8 jm8Var4 = em8Var.x;
                jm8Var4.U0(jm8Var4.f1);
                em8 em8Var5 = jm8Var4.X0;
                if (em8Var5 != null) {
                    em8Var5.a();
                    return;
                }
                return;
            case 5:
                jm8 jm8Var5 = em8Var.x;
                jm8Var5.U0(jm8Var5.f1);
                em8 em8Var6 = jm8Var5.X0;
                if (em8Var6 != null) {
                    em8Var6.a();
                    return;
                }
                return;
            case 6:
                jm8 jm8Var6 = em8Var.x;
                jm8Var6.G0();
                em8 em8Var7 = jm8Var6.X0;
                if (em8Var7 != null) {
                    em8Var7.a();
                    return;
                }
                return;
            case 7:
                jm8 jm8Var7 = em8Var.x;
                cn.g(jm8Var7.s1.b());
                jm8Var7.C0();
                em8 em8Var8 = jm8Var7.X0;
                if (em8Var8 != null) {
                    em8Var8.a();
                    return;
                }
                return;
            case 8:
                jm8 jm8Var8 = em8Var.x;
                jm8Var8.N0(false);
                em8 em8Var9 = jm8Var8.X0;
                if (em8Var9 != null) {
                    em8Var9.a();
                    return;
                }
                return;
            case 9:
                jm8 jm8Var9 = em8Var.x;
                im8 im8Var = jm8Var9.s1;
                im8Var.a.translated = false;
                gpb gpbVar = cq7.w1(jm8Var9.g2).S1().k;
                TL_stories.StoryItem storyItem = im8Var.a;
                gpbVar.k(storyItem.dialogId, storyItem);
                jm8Var9.Z();
                jm8Var9.W0(false);
                em8 em8Var10 = jm8Var9.X0;
                if (em8Var10 != null) {
                    em8Var10.a();
                    return;
                }
                return;
            case 10:
                jm8 jm8Var10 = em8Var.x;
                im8 im8Var2 = jm8Var10.s1;
                im8Var2.a.translated = true;
                jm8Var10.Z();
                fm8 fm8Var = jm8Var10.u1;
                if (fm8Var != null) {
                    nvb nvbVar = ((evb) fm8Var).d;
                    nvbVar.c1 = true;
                    nvbVar.U();
                }
                gpb gpbVar2 = cq7.w1(jm8Var10.g2).S1().k;
                TL_stories.StoryItem storyItem2 = im8Var2.a;
                gpbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                vl8 vl8Var = new vl8(em8Var, (byte) 0);
                yoc yocVar = cq7.w1(jm8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = im8Var2.a;
                jv jvVar = new jv(vl8Var, currentTimeMillis, (byte) 25);
                HashSet hashSet = yocVar.O;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String D0 = onc.D0();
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
                        tLMethod_messages_translateText.to_lang = yoc.E(D0);
                        yocVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new kq0(yocVar, storyItem3, D0, obj, jvVar, tL_textWithEntities, (byte) 7));
                    }
                }
                jm8Var10.W0(false);
                jm8Var10.L2 = true;
                jm8Var10.o0.E(true);
                em8 em8Var11 = jm8Var10.X0;
                if (em8Var11 != null) {
                    em8Var11.a();
                    return;
                }
                return;
            case 11:
                jm8 jm8Var11 = em8Var.x;
                jm8Var11.G0();
                em8 em8Var12 = jm8Var11.X0;
                if (em8Var12 != null) {
                    em8Var12.a();
                    return;
                }
                return;
            case 12:
                jm8 jm8Var12 = em8Var.x;
                cn.g(jm8Var12.s1.b());
                jm8Var12.C0();
                em8 em8Var13 = jm8Var12.X0;
                if (em8Var13 != null) {
                    em8Var13.a();
                    return;
                }
                return;
            case 13:
                jm8 jm8Var13 = em8Var.x;
                jm8Var13.N0(false);
                em8 em8Var14 = jm8Var13.X0;
                if (em8Var14 != null) {
                    em8Var14.a();
                    return;
                }
                return;
            case 14:
                cn6 cn6Var = cn6.Q;
                if (cn6Var != null) {
                    cn6Var.H();
                }
                em8 em8Var15 = em8Var.x.X0;
                if (em8Var15 != null) {
                    em8Var15.a();
                    return;
                }
                return;
            default:
                em8Var.x.i3.b();
                return;
        }
    }
}
