package defpackage;
public final class y8b implements Runnable {
    public final byte a;
    public final pcb b;
    public final long c;

    public y8b(pcb pcbVar, long j, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.W1(j);
                return;
            case 1:
                pcbVar.W1(j);
                return;
            case 2:
                u8b u8bVar = pcbVar.w3;
                pcbVar.z2(1, true, null);
                if (j > 0) {
                    cm.r(u8bVar);
                    cm.f3(u8bVar);
                    return;
                }
                return;
            case 3:
                pcbVar.W1(j);
                return;
            case 4:
                pcbVar.W1(j);
                return;
            case 5:
                pcbVar.S1(j);
                return;
            case 6:
                pcbVar.W1(j);
                return;
            case 7:
                ugb ugbVar = new ugb(pcbVar.getContext(), pcbVar.K0, this.c, 10, null, new gka(pcbVar, new boolean[]{false}, (byte) 29), 0L);
                ugbVar.setOnDismissListener(new eab(pcbVar, (byte) 0));
                ugbVar.show();
                return;
            case 8:
                pcbVar.S1(j);
                return;
            case 9:
                pcbVar.W1(j);
                return;
            case 10:
                pcbVar.S1(j);
                return;
            case 11:
                pcbVar.W1(j);
                return;
            default:
                pcbVar.S1(j);
                return;
        }
    }
}
