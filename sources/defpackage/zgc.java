package defpackage;

import android.content.SharedPreferences;
public final class zgc implements Runnable {
    public final byte a;
    public final khc b;

    public zgc(khc khcVar, byte b) {
        this.a = b;
        this.b = khcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        khc khcVar = this.b;
        switch (b) {
            case 0:
                v18 f = v18.f(khcVar.currentAccount);
                int i = ep7.z5;
                f.k(2, 512);
                return;
            default:
                khcVar.a.b();
                khcVar.b.b();
                khcVar.d.clear();
                SharedPreferences.Editor edit = khcVar.getUserConfig().j().edit();
                for (String str : khcVar.getUserConfig().j().getAll().keySet()) {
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
