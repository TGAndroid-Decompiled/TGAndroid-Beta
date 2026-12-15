package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xe8 implements View.OnClickListener {
    public final byte a;
    public final cf8 b;

    public xe8(cf8 cf8Var, byte b) {
        this.a = b;
        this.b = cf8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                hf8 hf8Var = cf8Var.x;
                dgb dgbVar = hf8Var.p1.b;
                if (dgbVar != null) {
                    dgbVar.a();
                    hf8Var.b1();
                }
                cf8 cf8Var2 = hf8Var.U0;
                if (cf8Var2 != null) {
                    cf8Var2.a();
                    return;
                }
                return;
            case 1:
                hf8 hf8Var2 = cf8Var.x;
                hf8Var2.o0();
                cf8 cf8Var3 = hf8Var2.U0;
                if (cf8Var3 != null) {
                    cf8Var3.a();
                    return;
                }
                return;
            case 2:
                cf8Var.x.e3.b();
                return;
            case 3:
                hf8 hf8Var3 = cf8Var.x;
                sy6.d0(hf8Var3.d2).R1(hf8Var3.c1);
                hf8Var3.t1.l0(hf8Var3.c1, true, false);
                cf8 cf8Var4 = hf8Var3.U0;
                if (cf8Var4 != null) {
                    cf8Var4.a();
                    return;
                }
                return;
            case 4:
                hf8 hf8Var4 = cf8Var.x;
                hf8Var4.U0(hf8Var4.c1);
                cf8 cf8Var5 = hf8Var4.U0;
                if (cf8Var5 != null) {
                    cf8Var5.a();
                    return;
                }
                return;
            case 5:
                hf8 hf8Var5 = cf8Var.x;
                hf8Var5.U0(hf8Var5.c1);
                cf8 cf8Var6 = hf8Var5.U0;
                if (cf8Var6 != null) {
                    cf8Var6.a();
                    return;
                }
                return;
            case 6:
                hf8 hf8Var6 = cf8Var.x;
                hf8Var6.G0();
                cf8 cf8Var7 = hf8Var6.U0;
                if (cf8Var7 != null) {
                    cf8Var7.a();
                    return;
                }
                return;
            case 7:
                hf8 hf8Var7 = cf8Var.x;
                bm.g(hf8Var7.p1.b());
                hf8Var7.C0();
                cf8 cf8Var8 = hf8Var7.U0;
                if (cf8Var8 != null) {
                    cf8Var8.a();
                    return;
                }
                return;
            case 8:
                hf8 hf8Var8 = cf8Var.x;
                hf8Var8.N0(false);
                cf8 cf8Var9 = hf8Var8.U0;
                if (cf8Var9 != null) {
                    cf8Var9.a();
                    return;
                }
                return;
            case 9:
                hf8 hf8Var9 = cf8Var.x;
                gf8 gf8Var = hf8Var9.p1;
                gf8Var.a.translated = false;
                pgb pgbVar = oj7.s1(hf8Var9.d2).O1().k;
                TL_stories.StoryItem storyItem = gf8Var.a;
                pgbVar.k(storyItem.dialogId, storyItem);
                hf8Var9.Z();
                hf8Var9.W0(false);
                cf8 cf8Var10 = hf8Var9.U0;
                if (cf8Var10 != null) {
                    cf8Var10.a();
                    return;
                }
                return;
            case 10:
                hf8 hf8Var10 = cf8Var.x;
                gf8 gf8Var2 = hf8Var10.p1;
                gf8Var2.a.translated = true;
                hf8Var10.Z();
                df8 df8Var = hf8Var10.r1;
                if (df8Var != null) {
                    smb smbVar = ((jmb) df8Var).d;
                    smbVar.Z0 = true;
                    smbVar.U();
                }
                pgb pgbVar2 = oj7.s1(hf8Var10.d2).O1().k;
                TL_stories.StoryItem storyItem2 = gf8Var2.a;
                pgbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                te8 te8Var = new te8(cf8Var, (byte) 0);
                lfc lfcVar = oj7.s1(hf8Var10.d2).l4;
                TL_stories.StoryItem storyItem3 = gf8Var2.a;
                hu huVar = new hu(te8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = lfcVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = bec.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        huVar.run();
                    } else if (hashSet.contains(obj)) {
                        huVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = lfc.E(C0);
                        lfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vo0(lfcVar, storyItem3, C0, obj, huVar, tL_textWithEntities, (byte) 6));
                    }
                }
                hf8Var10.W0(false);
                hf8Var10.I2 = true;
                hf8Var10.l0.E(true);
                cf8 cf8Var11 = hf8Var10.U0;
                if (cf8Var11 != null) {
                    cf8Var11.a();
                    return;
                }
                return;
            case 11:
                hf8 hf8Var11 = cf8Var.x;
                hf8Var11.G0();
                cf8 cf8Var12 = hf8Var11.U0;
                if (cf8Var12 != null) {
                    cf8Var12.a();
                    return;
                }
                return;
            case 12:
                hf8 hf8Var12 = cf8Var.x;
                bm.g(hf8Var12.p1.b());
                hf8Var12.C0();
                cf8 cf8Var13 = hf8Var12.U0;
                if (cf8Var13 != null) {
                    cf8Var13.a();
                    return;
                }
                return;
            case 13:
                hf8 hf8Var13 = cf8Var.x;
                hf8Var13.N0(false);
                cf8 cf8Var14 = hf8Var13.U0;
                if (cf8Var14 != null) {
                    cf8Var14.a();
                    return;
                }
                return;
            case 14:
                sg6 sg6Var = sg6.N;
                if (sg6Var != null) {
                    sg6Var.H();
                }
                cf8 cf8Var15 = cf8Var.x.U0;
                if (cf8Var15 != null) {
                    cf8Var15.a();
                    return;
                }
                return;
            default:
                cf8Var.x.f3.b();
                return;
        }
    }
}
