package kotlin_prep.deligation_prep

/*
* Delegation is used to delegate on object work to another object
* e.g: printer object work is passed to Printer
* */
class OfficePrinter(private val printer: Printer) : Printer by printer