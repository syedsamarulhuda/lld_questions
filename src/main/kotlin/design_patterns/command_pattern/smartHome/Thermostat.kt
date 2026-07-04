package design_patterns.command_pattern.smartHome

class Thermostat {

    private var temperature = 20

    fun setTemperature(temp: Int) {
        temperature = temp
        println("Temperature set to $temp")
    }

    fun getTemperature(): Int {
        return temperature
    }
}