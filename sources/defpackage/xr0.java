package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class xr0 extends no9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(fv6 fv6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < fv6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) fv6Var.n(i);
            for (int i2 = 0; i2 < botInfo.commands.size(); i2++) {
                TLRPC.BotCommand botCommand = botInfo.commands.get(i2);
                if (botCommand != null && botCommand.command != null) {
                    arrayList.add("/" + botCommand.command);
                    arrayList2.add(botCommand.description);
                    arrayList3.add(Boolean.valueOf(botCommand.ephemeral));
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        wr0 wr0Var = (wr0) pp9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            hr2 hr2Var = new hr2(2131231955, 0);
            hr2Var.a(ord.u6);
            hr2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            wr0Var.a.setText(spannableStringBuilder);
        } else {
            wr0Var.a.setText(str);
        }
        wr0Var.b.setText((CharSequence) this.d.get(i));
        wr0Var.c = str;
    }
}
