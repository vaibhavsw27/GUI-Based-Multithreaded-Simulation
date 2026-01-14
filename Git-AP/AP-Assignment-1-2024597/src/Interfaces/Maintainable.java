package Interfaces;

//doesnt need exceptions
public interface Maintainable
{
    void scheduleMaintenance();
    boolean needsMaintenance();
    void performMaintenance();
}
