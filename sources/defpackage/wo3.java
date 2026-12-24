package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_messages_composeMessageWithAI;
public final class wo3 {
    public static final vo3 c = new vo3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public wo3(int i) {
        this.a = i;
        try {
            pk7.u1(i).S1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(vo3 vo3Var, String str, uo3 uo3Var) {
        b();
        boolean z = vo3Var.d;
        TL_aicompose.AiComposeTone aiComposeTone = vo3Var.c;
        if (!z && aiComposeTone == null && vo3Var.e == null) {
            bm.g3(new uf3(uo3Var, (byte) 14));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = new TLMethod_messages_composeMessageWithAI();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod_messages_composeMessageWithAI.text = tL_textWithEntities;
        String str2 = vo3Var.e;
        if (str2 != null) {
            tLMethod_messages_composeMessageWithAI.translate_to_lang = str2;
        } else if (vo3Var.d) {
            tLMethod_messages_composeMessageWithAI.tone = TL_aicompose.InputAiComposeTone.fromDefault("voice");
        } else {
            tLMethod_messages_composeMessageWithAI.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
        }
        boolean[] zArr = new boolean[1];
        bm.h3(new n13(this, zArr, uo3Var, (byte) 8), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_composeMessageWithAI, new tc((byte) 0), new to3(this, zArr, currentTimeMillis, uo3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = pk7.u1(this.a).S1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
            if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
                arrayList.add(new vo3(aiComposeTone.title, aiComposeTone.emoji_id, aiComposeTone, false));
            }
        }
        return arrayList;
    }
}
