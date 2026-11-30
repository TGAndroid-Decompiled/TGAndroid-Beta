package defpackage;

import android.content.SharedPreferences;
public final class w0c implements Runnable {
    public final byte a;
    public final h1c b;

    public w0c(h1c h1cVar, byte b) {
        this.a = b;
        this.b = h1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h1c h1cVar = this.b;
        switch (b) {
            case 0:
                ep7 f = ep7.f(h1cVar.currentAccount);
                int i = ce7.s5;
                f.k(2, 512);
                return;
            default:
                h1cVar.a.b();
                h1cVar.b.b();
                h1cVar.d.clear();
                SharedPreferences.Editor edit = h1cVar.getUserConfig().j().edit();
                for (String str : h1cVar.getUserConfig().j().getAll().keySet()) {
                    if (str.startsWith("topics_load_offset_message_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_date_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_topic_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_end_reached_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                return;
        }
    }
}
