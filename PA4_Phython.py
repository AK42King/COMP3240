import random

def run_trial(should_switch: bool) -> bool:
    # Initialize doors
    doors = [0, 1, 2]
    
    # Randomly assign a car behind one door
    car = random.choice(doors)
    
    # Contestant randomly chooses one door
    contestant_choice = random.choice(doors)
    
    # Create a list of remaining doors after contestant's choice
    remaining_doors = [door for door in doors if door != contestant_choice]
    
    # Host randomly chooses a goat door from the remaining doors
    goat_door = random.choice([door for door in remaining_doors if door != car])
    
    # Remove the goat door from remaining doors
    remaining_doors.remove(goat_door)
    
    # If should_switch is True, contestant switches to the other door
    if should_switch:
        contestant_choice = remaining_doors[0]

    # Check if the contestant's final choice has the car
    return contestant_choice == car

def run_experiment(num_trials: int, should_switch: bool) -> float:
    # Run the specified number of trials and count the wins
    wins = sum(run_trial(should_switch) for _ in range(num_trials))
    
    # Calculate the winning percentage
    return (wins / num_trials)

def main():
    num_trials = 1000
    
    # Run experiment with switching doors
    should_switch = True
    prob_switch = run_experiment(num_trials, should_switch)
    
    # Run experiment without switching doors
    should_switch = False
    prob_stay = run_experiment(num_trials, should_switch)
    
    # Print the results
    print(f"Probability of winning when switching: {prob_switch:.2f}%")
    print(f"Probability of winning when staying: {prob_stay:.2f}%")

if __name__ == "__main__":
    main()
